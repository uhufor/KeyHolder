## KeyHolder

Compose Multiplatform 기반의 Android/iOS 크로스 플랫폼 앱 예제 프로젝트입니다. 앱 제작에 사용할 공통 기반 코드를 구축하고, 화면 구성/내비게이션/DI 패턴을 검증하는 것을 목표로 합니다.

---

### 기술 스택
- **Compose Multiplatform**: UI 레이어 공통화
- **Android / iOS**: 단일 코드베이스로 멀티 플랫폼 지원
- **Decompose**: 멀티플랫폼 내비게이션/컴포넌트 라이프사이클
- **Koin**: 의존성 주입(멀티플랫폼 대응)

---

### 프로젝트 구조
- `composeApp/`
  - `src/commonMain/`: 공통 비즈니스 로직, UI, DI 모듈 정의
  - `src/androidMain/`: Android 전용 구현 코드
  - `src/commonTest/`: 공통 테스트 코드
  - `build.gradle.kts`: 모듈 Gradle 스크립트
- `iosApp/`
  - `iosApp.xcodeproj`: iOS 실행 타깃
  - `iosApp/ContentView.swift`: iOS 엔트리 연결부
- 루트 Gradle 설정
  - `settings.gradle.kts`, `build.gradle.kts`, `gradle.properties`
  - 버전 카탈로그: `gradle/libs.versions.toml`

---

### 개발 환경
- JDK 17 이상
- Android Studio 최신 버전(Compose Multiplatform/KMP 플러그인 지원)
- Xcode 최신 버전, CocoaPods(필요 시)
- Kotlin Multiplatform(Compose Multiplatform) 플러그인

---

### 빌드 및 실행

#### Android
- Android Studio에서 `composeApp`를 실행 대상 모듈로 선택 후 에뮬레이터/디바이스 실행
- 또는 Gradle 명령:
  - 디버그 빌드: `./gradlew :composeApp:assembleDebug`
  - 설치: `./gradlew :composeApp:installDebug`

#### iOS
- `iosApp/iosApp.xcodeproj`를 Xcode로 열고 런 스킴 선택 후 실행
- 최초 실행 시 KMP 빌드가 함께 수행됩니다. 문제가 있을 경우 루트에서 Gradle 동기화 후 재시도하세요.

---

### 아키텍처 개요
- **Presentation(UI)**: Compose Multiplatform 기반 공통 UI 구성(`commonMain`). 플랫폼별 엔트리에서 공통 UI를 호스팅
- **Navigation**: Decompose 컴포넌트 모델로 화면 스택/라우팅 관리
- **DI**: Koin을 통해 공용/플랫폼별 모듈 로딩
  - 공용 모듈: `commonMain`에서 정의
  - Android/iOS 전용 모듈: 각 플랫폼 소스셋에 정의 후 합쳐서 시작 시 주입
- **공통/플랫폼 분리**: `expect/actual`로 네이티브 기능 접근 필요 시 플랫폼별 구현 제공

---

### 코드 진입점 가이드
- 공통 UI/로직: `composeApp/src/commonMain/`
- Android 전용 코드: `composeApp/src/androidMain/`
- iOS 런처 및 호스팅: `iosApp/`

---

### 버전 및 의존성 관리
- `gradle/libs.versions.toml`에서 라이브러리 버전 일괄 관리
- 주요 라이브러리: Compose Multiplatform, Decompose, Koin(KMP)

---

### 유용한 Gradle 태스크
- 전체 정리 빌드: `./gradlew clean build`
- Android 디버그 설치: `./gradlew :composeApp:installDebug`

---

### 향후 확장
- 피처 모듈 단위의 Decompose 컴포넌트 분리
- 네트워킹/데이터 계층(Ktor/SQLDelight 등) 공통화
- 테스트 전략(commonTest + 플랫폼별 테스트) 보강
