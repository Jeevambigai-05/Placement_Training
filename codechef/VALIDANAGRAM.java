public static boolean isAnagram(String s, String t) {
   if (s.length() != t.length()) {
        return false;
    }

    for (int i = 0; i < s.length(); i++) {

        boolean found = false;

        for (int j = 0; j < t.length(); j++) {

            if (s.charAt(i) == t.charAt(j)) {
                found = true;

                t = t.substring(0, j) + t.substring(j + 1);
                break;
            }
        }

        if (found == false) {
            return false;
        }
    }

    return true;
}
