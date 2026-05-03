from fastapi import FastAPI, UploadFile, File
import shutil
import os
import uuid
from model import analyze_pdf_semantic

app = FastAPI(title="NLP Analysis Service")

UPLOAD_DIR = "temp_uploads"
os.makedirs(UPLOAD_DIR, exist_ok=True)

@app.post("/analyze")
async def analyze_document(file: UploadFile = File(...)):
    file_id = str(uuid.uuid4())
    file_path = os.path.join(UPLOAD_DIR, f"{file_id}_{file.filename}")

    with open(file_path, "wb") as buffer:
        shutil.copyfileobj(file.file, buffer)
    
    try:
        results = analyze_pdf_semantic(file_path)
        return{
            "status": "success",
            "filename": file.filename,
            "analysis": results 
        }
    finally:
        if os.path.exists(file_path):
            os.remove(file_path)
if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8000)