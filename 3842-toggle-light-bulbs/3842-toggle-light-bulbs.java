class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn = new boolean[101];

        for (int i = 0; i < bulbs.size(); i++) {
            int bulb = bulbs.get(i);
            isOn[bulb] = !isOn[bulb];
        }

        List<Integer> result = new ArrayList<>();
        for (int bulb = 1; bulb <= 100; bulb++) {
            if (isOn[bulb]) {
                result.add(bulb);
            }
        }

        return result;
    }
}