from fastapi import FastAPI
from pydantic import BaseModel
from typing import Optional
import random

app = FastAPI(title="AI Verification Service")

class IncidentIn(BaseModel):
    reporter: Optional[str]
    latitude: float
    longitude: float
    description: Optional[str]

class VerificationOut(BaseModel):
    verified: bool
    confidence: float

@app.post('/verify', response_model=VerificationOut)
def verify_incident(inc: IncidentIn):
    # Stubbed logic: random confidence based on keywords
    text = (inc.description or '').lower()
    score = 0.5
    if 'fire' in text: score = 0.9
    if 'accident' in text: score = 0.8
    # small randomness
    score = min(0.99, max(0.01, score + (random.random()-0.5)*0.2))
    return VerificationOut(verified=score>0.6, confidence=score)
