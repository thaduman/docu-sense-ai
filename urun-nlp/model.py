import pdfplumber
import nltk
import numpy as np
import os
import torch
from sentence_transformers import SentenceTransformer, util
from transformers import AutoModelForSeq2SeqLM, AutoTokenizer
from typing import List, Dict

os.environ["KMP_DUPLICATE_LIB_OK"] = "TRUE"
nltk.download('punkt', quiet=True)

embedder = SentenceTransformer("sentence-transformers/paraphrase-multilingual-MiniLM-L12-v2")

model_name = "csebuetnlp/mT5_multilingual_XLSum"
tokenizer = AutoTokenizer.from_pretrained(model_name)
model = AutoModelForSeq2SeqLM.from_pretrained(model_name)

def extract_text(pdf_path):
    text = ""
    with pdfplumber.open(pdf_path) as pdf:
        for page in pdf.pages:
            t = page.extract_text()
            if t:
                text += t + "\n"
    return text

def split_sentences(text):
    return nltk.sent_tokenize(text, language="turkish")

def semantic_search(sentences, query, threshold=0.55):
    sentence_embeddings = embedder.encode(sentences, convert_to_tensor=True)
    query_embedding = embedder.encode(query, convert_to_tensor=True)
    scores = util.cos_sim(query_embedding, sentence_embeddings)[0]
    matched_indices = [i for i, score in enumerate(scores) if score >= threshold]
    return matched_indices, scores

def build_chunks(sentences, indices, window=2):
    chunks = []
    visited = set()
    for idx in indices:
        start = max(0, idx - window)
        end = min(len(sentences), idx + window + 1)
        if (start, end) not in visited:
            visited.add((start, end))
            chunks.append(" ".join(sentences[start:end]))
    return chunks

def summarize(text):
    word_count = len(text.split())
    if word_count < 30:
        return text

    inputs = tokenizer(
        "summarize: " + text, 
        return_tensors="pt", 
        max_length=512, 
        truncation=True
    )
    
    outputs = model.generate(
        inputs["input_ids"], 
        max_length=80, 
        min_length=25, 
        length_penalty=2.0, 
        num_beams=4, 
        early_stopping=True
    )
    
    return tokenizer.decode(outputs[0], skip_special_tokens=True)

def analyze_pdf_semantic(pdf_path):
    queries = ["gecikme cezası", "ödeme koşulları", "teknik yeterlilik"]
    text = extract_text(pdf_path)
    sentences = split_sentences(text)
    all_result = []
    for query in queries:
        indices, _ = semantic_search(sentences, query)
        chunks = build_chunks(sentences, indices)
        for chunk in chunks:
            all_result.append({
                "query": query,
                "chunk": chunk,
                "summary": summarize(chunk)
            })
    return all_result

if __name__ == "__main__":
    path = "test_sartname.pdf"
    
    if os.path.exists(path):
        results = analyze_pdf_semantic(path)
        print("\n--- ANALİZ SONUÇLARI ---\n")
        for res in results:
            print(f"SORGU: {res['query']}")
            print(f"BULUNAN PARÇA: {res['chunk']}")
            print(f"YAPAY ZEKA ÖZETİ: {res['summary']}")
            print("-" * 30)
    else:
        print(f"Hata: {path} dosyası bulunamadı!")