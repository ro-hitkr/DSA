class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        HashMap<Integer, Integer> hm = new HashMap<>();
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            int bulb = bulbs.get(i);
            hm.put(bulb, hm.getOrDefault(bulb, 0)+1);
        }

       for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {
            if (entry.getValue() % 2 != 0) {
        arr.add(entry.getKey());
    }
}


            
        Collections.sort(arr);
        return arr;
    }
}