package service;

public class MbtiService {

    /**
     * answers: 12개 (1~5)
     * 0~2 : E/I
     * 3~5 : S/N
     * 6~8 : T/F
     * 9~11: J/P
     */
    public String calculateMbti(int[] answers) {
        if (answers == null || answers.length != 12) {
            return "ISTP"; // 기본값
        }

        int ei = answers[0] + answers[1] + answers[2];
        int sn = answers[3] + answers[4] + answers[5];
        int tf = answers[6] + answers[7] + answers[8];
        int jp = answers[9] + answers[10] + answers[11];

        char eOrI  = (ei >= 3 * 3) ? 'E' : 'I';
        char sOrN  = (sn >= 3 * 3) ? 'S' : 'N';
        char tOrF  = (tf >= 3 * 3) ? 'T' : 'F';
        char jOrP  = (jp >= 3 * 3) ? 'J' : 'P';

        return new String(new char[]{eOrI, sOrN, tOrF, jOrP});
    }
}
