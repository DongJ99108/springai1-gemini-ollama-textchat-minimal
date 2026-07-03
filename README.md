# Spring AI Gemini / Ollama Text Chat 최소 예제

기존 멀티 AI 예제에서 OpenAI, 이미지 생성, 비전, SQL, Tool 기능을 제거하고 Gemini와 Ollama 텍스트 채팅만 남긴 최소 예제입니다.

## 포함 기능

- 정적 HTML UI: `src/main/resources/static/index.html`
- 텍스트 채팅 API: `POST /api/chat`
- Gemini 선택 가능
- Ollama 선택 가능
- Spring AI `ChatClient` 사용

## 실행 전 준비

### 1. Gemini 사용

환경 변수에 Gemini API Key를 등록합니다.

Windows PowerShell:

```powershell
$env:GEMINI_API_KEY="본인_API_KEY"
```

### 2. Ollama 사용

Ollama 서버를 실행하고 모델을 준비합니다.

```bash
ollama serve
ollama pull gemma3:1b
```

다른 모델을 쓰려면 `application.yaml`의 `OLLAMA_CHAT_MODEL` 기본값을 바꾸거나 환경 변수로 지정합니다.

## 실행

```bash
./gradlew bootRun
```

Windows:

```powershell
.\gradlew.bat bootRun
```

브라우저 접속:

```text
http://localhost:8080/
```

## API 직접 호출 예시

```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"provider":"gemini","message":"JWT를 쉽게 설명해줘"}'
```

```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"provider":"ollama","message":"Spring Boot를 쉽게 설명해줘"}'
```

## 핵심 파일

```text
build.gradle
src/main/resources/application.yaml
src/main/resources/static/index.html
src/main/java/com/example/springai1/Springai1Application.java
src/main/java/com/example/springai1/controller/ChatApiController.java
src/main/java/com/example/springai1/service/AiChatService.java
src/main/java/com/example/springai1/dto/ChatRequest.java
src/main/java/com/example/springai1/dto/ChatResponse.java
```
