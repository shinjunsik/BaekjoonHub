# 알고리즘 문제 풀이 기록

[백준(Baekjoon Online Judge)](https://www.acmicpc.net/)과 [프로그래머스](https://school.programmers.co.kr/learn/challenges)에서 맞힌 문제의 풀이 코드를 모아두는 레포지토리입니다.
문제를 맞히면 [BaekjoonHub](https://github.com/BaekjoonHub/BaekjoonHub) 크롬 확장이 코드와 문제 요약을 자동으로 커밋합니다.

- 백준: [jun03031](https://www.acmicpc.net/user/jun03031)
- solved.ac: [jun03031](https://solved.ac/profile/jun03031)

## 사용 언어

| 언어 | 비고 |
| --- | --- |
| Java | 주력 언어 (백준 제출 환경에 맞춰 Java 15 기준) |
| Python 3 | 초반에 푼 일부 문제 |

## 폴더 구조

```
백준/
├── Bronze/
├── Silver/
└── Gold/
    └── {문제 번호}. {문제 이름}/
        ├── README.md     # 문제 설명, 분류, 성능 요약, 제출 일자
        ├── {문제 이름}.java
        └── NOTE.md       # 직접 정리한 풀이 노트 (선택)

프로그래머스/
├── 0/
├── 1/
└── 2/
    └── {문제 번호}. {문제 이름}/
```

백준은 티어(Bronze·Silver·Gold), 프로그래머스는 레벨(0·1·2…)별로 폴더가 나뉘고, 문제마다 폴더가 하나씩 생깁니다.
각 문제의 `README.md`에는 문제 링크, 알고리즘 분류, 메모리·시간, 제출 일자가 자동으로 정리됩니다.

## 풀이 노트

자동 생성되는 문제별 `README.md`는 재제출 시 덮어써질 수 있어서, 직접 정리하는 메모는 같은 폴더의 `NOTE.md`에 따로 작성합니다.
루트의 [`NOTE_TEMPLATE.md`](./NOTE_TEMPLATE.md)를 복사해서 사용합니다.

## 학습 방향

- 매일 **백준 또는 프로그래머스에서 1문제 이상** 풀기
- 백준: 「단계별로 풀어보기」를 순서대로 진행
- 프로그래머스: 코딩테스트 연습을 Lv.1 → Lv.2 → Lv.3 순서로 진행
- 목표 난이도: 코딩테스트 수준인 백준 실버 상위~골드, 프로그래머스 Lv.2~3
