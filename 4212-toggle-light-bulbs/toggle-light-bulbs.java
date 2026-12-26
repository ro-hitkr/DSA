class Solution { public java.util.List<Integer> toggleLightBulbs(java.util.List<Integer> bulbs) { 

        HashSet<Integer> hs = new HashSet<>();
        for(int bulb:bulbs){
            if(!hs.add(bulb)){
                hs.remove(bulb);
            }
        }
        ArrayList<Integer> arr = new ArrayList<>(hs);
        Collections.sort(arr);
        return arr;
    }

    
    } 