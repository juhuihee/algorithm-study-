import java.util.Arrays;
/**
 * [프로그래머스] 대충 만든 자판
 * https://school.programmers.co.kr/learn/courses/30/lessons/160586
 * Level 1 | 연습문제
 */
public class PressingTheKeypad {
  public int[] solution(String[] keymap, String[] targets) {

    // 1. 알파벳별 최소 키 입력 횟수 저장
    int[] minPress = new int[26];
    Arrays.fill(minPress, Integer.MAX_VALUE);

    // 2. keymap을 순회하며 최소 입력 횟수 갱신
    for (String key : keymap) {
      for (int i = 0; i < key.length(); i++) {

        char ch = key.charAt(i);
        int index = ch - 'A';

        minPress[index] = Math.min(minPress[index], i + 1);
      }
    }

    // 3. targets의 각 문자열을 작성하는 데 필요한 횟수 계산
    int[] answer = new int[targets.length];

    for (int i = 0; i < targets.length; i++) {

      int count = 0;

      for (int j = 0; j < targets[i].length(); j++) {

        char ch = targets[i].charAt(j);
        int index = ch - 'A';

        // 해당 문자를 입력할 수 없는 경우
        if (minPress[index] == Integer.MAX_VALUE) {
          count = -1;
          break;
        }

        count += minPress[index];
      }

      answer[i] = count;
    }

    return answer;
  }

  public static void main(String[] args) {

    PressingTheKeypad solution = new PressingTheKeypad();

    // 테스트 1
    String[] keymap1 = { "ABACD", "BCEFD" };
    String[] targets1 = { "ABCD", "AABB" };

    System.out.println(
        Arrays.toString(solution.solution(keymap1, targets1)));
    // 예상 결과: [9, 4]

    // 테스트 2
    String[] keymap2 = { "AA" };
    String[] targets2 = { "B" };

    System.out.println(
        Arrays.toString(solution.solution(keymap2, targets2)));
    // 예상 결과: [-1]

    // 테스트 3
    String[] keymap3 = { "AGZ", "BSSS" };
    String[] targets3 = { "ASA", "BGZ" };

    System.out.println(
        Arrays.toString(solution.solution(keymap3, targets3)));
    // 예상 결과: [4, 6]

    // 테스트 4: 같은 문자가 여러 위치에 있는 경우
    String[] keymap4 = { "ABACA", "AAAA" };
    String[] targets4 = { "AAA", "BC" };

    System.out.println(
        Arrays.toString(solution.solution(keymap4, targets4)));
    // 예상 결과: [3, 4]

    // 테스트 5: 여러 키에 같은 문자가 있는 경우
    String[] keymap5 = { "XYZ", "ABC" };
    String[] targets5 = { "ABCXYZ", "ZZZ" };

    System.out.println(
        Arrays.toString(solution.solution(keymap5, targets5)));
    // 예상 결과: [6, 3]
  }
}
