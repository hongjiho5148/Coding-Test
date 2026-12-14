class Solution {
    public String solution(String[] cards1, String[] cards2, String[] goal) {
        int idx1 = 0; // cards1 현재 위치
        int idx2 = 0; // cards2 현재 위치

        for (String g : goal) {
            if (idx1 < cards1.length && cards1[idx1].equals(g)) {
                idx1++; // cards1 앞에서 꺼냄
            } else if (idx2 < cards2.length && cards2[idx2].equals(g)) {
                idx2++; // cards2 앞에서 꺼냄
            } else {
                return "No"; // 둘 다 없으면 실패
            }
        }

        return "Yes";
    }
}