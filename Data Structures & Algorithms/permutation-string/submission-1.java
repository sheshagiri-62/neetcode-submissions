class Solution {

    public boolean checkInclusion(String s1, String s2) {

        if (s1.length() > s2.length()) {
            return false;
        }

        int[] freq = new int[26];
        int[] windowFreq = new int[26];

        int windowSize = s1.length();


        // Frequency of s1
        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'a']++;
        }


        // Build first window
        for (int i = 0; i < windowSize; i++) {
            windowFreq[s2.charAt(i) - 'a']++;
        }


        // Check first window
        if (Arrays.equals(freq, windowFreq)) {
            return true;
        }


        // Slide the window
        for (int right = windowSize; right < s2.length(); right++) {

            // New character enters
            windowFreq[s2.charAt(right) - 'a']++;


            // Old character leaves
            int left = right - windowSize;

            windowFreq[s2.charAt(left) - 'a']--;


            // Compare frequencies
            if (Arrays.equals(freq, windowFreq)) {
                return true;
            }
        }

        return false;
    }
}