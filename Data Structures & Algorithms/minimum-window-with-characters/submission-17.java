class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) {
            return "";
        }

        Set<Character> chars = new HashSet<>(); 
        Map<Character, Integer> count = new HashMap<>();

        for (char c : t.toCharArray()) {
            chars.add(c);
            if (count.containsKey(c)) {
                count.put(c, count.get(c) + 1);
            } else {
                count.put(c, 1);
            }
        }

        for (int i = 0; i < t.length(); i++) {
            char c = s.charAt(i);
            if (chars.contains(c)) {
                count.put(c, count.get(c) - 1);  
            }
        }

        int l = 0;
        int r = t.length() - 1;
        int minl = 0;
        int minr = s.length();
        boolean found = false;
        boolean isSubstring = isSubstring(count);

        while (l <= s.length() - t.length() + 1) {
            if (isSubstring) {
                found = true;
                if (r - l < minr - minl) {
                    minl = l; 
                    minr = r + 1;
                }
                char removed = s.charAt(l);
                if (chars.contains(removed)) {
                    count.put(removed, count.get(removed) + 1);  
                    isSubstring = isSubstring(count);
                }
                l++;
            } else {
                if (r == s.length() - 1) {
                    break;
                }
                r++;
                char added = s.charAt(r);
                if (chars.contains(added)) {
                    count.put(added, count.get(added) - 1);
                    isSubstring = isSubstring(count);
                }
            }
        }

        System.out.println("l: " + l + " r: " + r);
        System.out.println(found);

        return found ? s.substring(minl, minr) : "";
    }

    boolean isSubstring(Map<Character, Integer> count) {
        for (Integer i : count.values()) {
            if (i > 0) {
                return false;
            }
        }

        return true;
    }
}
