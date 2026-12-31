import java.util.*;
import java.util.Scanner;

# START OF CLASS DEFINITIONS

public class ListNode {
     int val;
     ListNode next;
     ListNode() {}
     ListNode(int val) { this.val = val; }
     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}


# END OF CLASS DEFITIONS

public class Solutions
{
/*
    1. PROBLEM DESCRIPTION (https://leetcode.com/problems/two-sum/)
*/
public int[] twoSum(int[] nums, int target) {
    HashMap<Integer, Integer> hmap = new HashMap<Integer, Integer>();
    int cur_num = 0;
    for(int i=0; i<nums.length; i++)
    {
        cur_num = nums[i];
        if hmap.containsKey(target-nums[i])
            return new int[]{hmap.get(target-nums[i]), i};
    }
    return new int[]{-1,-1};
}

/*
    2. PROBLEM DESCRIPTION (https://leetcode.com/problems/add-two-numbers/)
*/
public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
    int carry = 0, cur_sum=0, countl1 = 0, count_l2 = 0;
    ListNode prevhead = l1, main_head = l1;
    while(l1!=null && l2!=null)
    {
        cur_sum = l1.val + l2.val + carry;
        carry = cur_sum/10;
        l1.val = cur_sum%10;
        prevhead = l1;
        l1 = l1.next;
        l2 = l2.next;
    }
    if(l2!=null)
        prevhead.next = l2;
    l1 = prevhead.next;
    while(carry!=0 && l1!=null)
    {
        if(l1.val == 9)
            l1.val = 0;
        else
        {
            l1.val++;
            carry = 0;
            break;
        }
        prevhead = l1;
        l1 = l1.next;
    }
    if(carry!=0)
        prevhead.next = new ListNode(carry);
    return main_head;
}

/*
    3. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-substring-without-repeating-characters/)
*/
public int lengthOfLongestSubstring(String s) {
    int[] hmap = new int[128];
    Arrays.fill(hmap, -1);
    int start_idx = 0, end_idx = 0, max_len = 0;
    char s_arr[] = s.toCharArray();
    while (end_idx<s.length())
    {
        char cur_c = s_arr[end_idx++];
        start_idx = Math.max(start_idx, hmap[cur_c]);
        hmap[cur_c] = end_idx;
        // System.out.println(cur_c+" "+start_idx+" "+end_idx);
        max_len = Math.max(max_len,end_idx - start_idx);
    }
    return max_len;
}

/*
    4. PROBLEM DESCRIPTION (https://leetcode.com/problems/reverse-integer/)
*/
public int reverse(int x) {
    int result = 0, cur_dig=0;
    while(x!=0)
    {
        cur_dig = x%10;
        if (result>0 && ((Integer.MAX_VALUE/10 < result) || ((Integer.MAX_VALUE/10 == result) && (cur_dig>Integer.MAX_VALUE%10))))
            return 0;
        if (result < 0 &&((Integer.MIN_VALUE/10 > result) || ((Integer.MIN_VALUE/10 == result) && (cur_dig<Integer.MIN_VALUE%10))))
            return 0;
        result = result*10 + cur_dig;
        x /= 10;
    }
    return result;
}

/*
    5. PROBLEM DESCRIPTION (https://leetcode.com/problems/string-to-integer-atoi/)
*/
public int myAtoi(String s) {
    int idx = 0, result=0, sign = 1;
    char s_arr[] = s.toCharArray();
    if(s.length()==0)
        return 0;
    while(idx<s.length() && s_arr[idx]==' ')
        idx++;
    if(idx==s.length())
        return 0;
    if("+-".indexOf(s_arr[idx])>=0)
        if(s_arr[idx++]=='-')
            sign = -1;
    while(idx<s.length())
    {
        char cur_c = s_arr[idx++];
        if(!Character.isDigit(cur_c))
            return result * sign;
        int cur_int = cur_c - '0';
        if(sign>0 && ((Integer.MAX_VALUE/10 < result) || ((Integer.MAX_VALUE/10 == result) && (Integer.MAX_VALUE%10 < cur_int))))
            return Integer.MAX_VALUE;
        if(sign<0 && (Integer.MIN_VALUE/10 > sign*result || ((Integer.MIN_VALUE/10 == sign*result) && (Integer.MIN_VALUE%10 > sign*cur_int))))
            return Integer.MIN_VALUE;
        result = result*10 + cur_int;
    }
    return result * sign;
}

/*
    6. PROBLEM DESCRIPTION (https://leetcode.com/problems/palindrome-number/)
*/
public boolean isPalindrome(int x) {
    if(x<0)
        return false;
    int orig_x = x, palin = 0;
    while(x>0)
    {
        palin = palin *10 + x%10;
        x /= 10;
    }
    return palin ==orig_x;
}

/*
    7. PROBLEM DESCRIPTION (https://leetcode.com/problems/integer-to-roman/)
*/
public String intToRoman(int num) {
    int map_keys[] = new int[] {1, 4, 5, 9, 10, 40, 50, 90, 100, 400, 500, 900, 1000};
    String map_values[] = new String[]{"I", "IV", "V", "IX", "X", "XL", "L", "XC", "C", "CD", "D", "CM", "M"};
    int idx= map_keys.length-1;
    StringBuilder sb = new StringBuilder();
    while(num>0)
    {
        // System.out.println(num+" "+idx);
        if(num>=map_keys[idx])
        {
            sb.append(map_values[idx]);
            num -= map_keys[idx];
        }
        else
            idx--; 
    }
    return sb.toString();
}

/*
    8. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-common-prefix/)
*/
public String longestCommonPrefix(String[] strs) {
    for(int i=0;i<strs[0].length();i++)
    {
        char cur_c = strs[0].charAt(i);
        for(int j=0; j<strs.length;j++)
            if(i>=strs[j].length() || strs[j].charAt(i)!=cur_c)
                return strs[0].substring(0,i);
    }
    return strs[0];
}

/*
    9. PROBLEM DESCRIPTION (https://leetcode.com/problems/valid-parentheses/)
*/
public boolean isValid(String s) {
    Stack<Character> stck = new Stack<Character>();
    for(char c: s.toCharArray())
    {
        if(c == '}' || c == ')' || c==']')
        {
            if(stck.isEmpty())
                return false;
            if(c=='}' && stck.peek()!='{')
                return false;
            if(c==']' && stck.peek()!='[')
                return false;
            if(c==')' && stck.peek()!='(')
                return false;
            stck.pop();
        }
        else
            stck.push(c);
    }
    return stck.isEmpty();
}

/*
    10. PROBLEM DESCRIPTION (https://leetcode.com/problems/merge-two-sorted-lists/)
*/
public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
    ListNode dummy = new ListNode(), head = dummy;
    while(list1!=null && list2!=null)
    {
        if(list1.val <= list2.val)
        {
            dummy.next = list1;
            list1 = list1.next;
        }
        else
        {
            dummy.next = list2;
            list2 =list2.next;
        }
        dummy = dummy.next;
    }
    if(list1 != null)
        dummy.next = list1;
    else
        dummy.next = list2;
    return head.next;
}

/*
    11. PROBLEM DESCRIPTION (https://leetcode.com/problems/remove-duplicates-from-sorted-array/)
*/
public int removeDuplicates(int[] nums) {
    int current_ptr = 1;
    for(int i=1;i<nums.length;i++)
    {
        if(nums[i] != nums[i-1])
            nums[current_ptr++] = nums[i];
    }
    return current_ptr;
}

/*
    12. PROBLEM DESCRIPTION (https://leetcode.com/problems/remove-element/)
*/
public int removeElement(int[] nums, int val) {
    int cur_ptr = 0;
    for (int i=0; i<nums.length; i++)
    {
        if(nums[i] != val)
            nums[cur_ptr++] = nums[i];
    }
    return cur_ptr;
}

/*
13. PROBLEM DESCRIPTION (https://leetcode.com/problems/count-and-say/)
*/
public String countAndSay(int n) {
    StringBuilder sb = new StringBuilder(), next_sb;
    String prev_string = "1", next_string = "";
    if(n==1)
        return prev_string;
    for(int i=1; i<n;i++)
    {
        int cur_idx = 1, cur_num=1;
        char c = prev_string.charAt(0);
        next_sb = new StringBuilder();
        while(cur_idx<prev_string.length())
        {
            if(prev_string.charAt(cur_idx)==c)
                cur_num++;
            else
            {
                next_sb.append(cur_num);
                next_sb.append(c);
                cur_num = 1;
                c = prev_string.charAt(cur_idx);
            }
            cur_idx++;
        }
        next_sb.append(cur_num);
        next_sb.append(c);
        prev_string = next_sb.toString();
    }
    return prev_string;
}

/*
    14. PROBLEM DESCRIPTION (https://leetcode.com/problems/search-insert-position/)
*/
public int searchInsert(int[] nums, int target) {
    int lb = 0, ub = nums.length, mid;
    while(lb<ub)
    {
        mid = lb + (ub-lb)/2;
        if(nums[mid] < target)
            lb = mid+1;
        else if(nums[mid] > target)
            ub = mid;
        else
            return mid;
    }
    return lb;
}

/*
    15. PROBLEM DESCRIPTION (https://leetcode.com/problems/plus-one/)
*/
public int[] plusOne(int[] digits) {
    for(int i = digits.length-1; i>=0; i--)
    {
        if(digits[i]!=9)
        {
            digits[i]+=1;
            return digits;
        }
        else
            digits[i] = 0;
    }
    int new_arr[] = new int[digits.length+1];
    Arrays.fill(new_arr, 0);
    new_arr[0] = 1;
    return new_arr;
}

/*
    16. PROBLEM DESCRIPTION (https://leetcode.com/problems/sqrtx/)
*/
public int mySqrt(int x) {
    long lb = 0, ub = Math.max(1,x/2),mid;
    while(lb<ub)
    {
        mid = lb + (ub-lb)/2;
        if((mid*mid<=x) && (mid+1)*(mid+1)>x)
            return (int)mid;
        else if(mid*mid>x)
            ub = mid;
        else
            lb = mid+1;
    }
    return (int)lb;
}

/*
    17. PROBLEM DESCRIPTION (https://leetcode.com/problems/length-of-last-word/)
*/
public int lengthOfLastWord(String s) {
    String split[] = s.split(" ");
    return split[split.length-1].length();
}

/*
    18. PROBLEM DESCRIPTION (https://leetcode.com/problems/add-binary/)
*/
public String addBinary(String a, String b) {
    int a_index = a.length()-1, b_index = b.length()-1, carry=0;
    StringBuffer sb = new StringBuffer();
    while( a_index>=0 || b_index>=0 || carry>0)
    {
        int cur_a = 0, cur_b = 0;
        if(a_index >= 0)
            cur_a = (int)(a.charAt(a_index)-'0');
        if(b_index >= 0)
            cur_b = (int)(b.charAt(b_index)-'0');
        int total = cur_a + cur_b + carry;
        if(total%2 == 0)
            sb.append("0");
        else
            sb.append("1");
        carry = 0;
        if(total>1)
            carry = 1;
        a_index -=1;
        b_index -=1;
    }
    return sb.reverse().toString();
}

/*
    19. PROBLEM DESCRIPTION (https://leetcode.com/problems/climbing-stairs/)
*/
public int climbStairs(int n) {
    int dp[] = new int[n+1];
    dp[1] = dp[0] = 1;
    for(int i=2; i<=n; i++)
        dp[i] = dp[i-1]+ dp[i-2];
    return dp[n];
}

/*
    20. PROBLEM DESCRIPTION (https://leetcode.com/problems/merge-sorted-array/)
*/
public void merge(int[] nums1, int m, int[] nums2, int n) {
    int index1 = m-1, index2 = n-1;
    while(index2>=0)
    {
        if(index1<0 || nums2[index2]>=nums1[index1])
        {
            nums1[index1+index2+1] = nums2[index2];
            index2 -= 1; 
        }
        else
        {
            nums1[index1+index2+1] = nums1[index1];
            index1 -= 1;
        }
    }
}

/*
    21. PROBLEM DESCRIPTION (https://leetcode.com/problems/single-number/)
*/
public int singleNumber(int[] nums) {
    int xor_val = 0;
    for (int x: nums)
        xor_val ^= x;
    return xor_val;
}

/*
    22. PROBLEM DESCRIPTION (https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)
*/
public int maxProfit(int[] prices) {
    int cur_min = prices[0], profit = 0;
    for(int x:prices)
    {
        profit = Math.max(profit, x-cur_min);
        cur_min = Math.min(cur_min, x);
    }
    return profit;
}

/*
    23. PROBLEM DESCRIPTION (https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/)
*/
public int maxProfit(int[] prices) {
    int profit = 0;
    for(int i=1;i<prices.length;i++)
        profit += Math.max(0, prices[i] - prices[i-1]);
    return profit;
}

/*
    24. PROBLEM DESCRIPTION (https://leetcode.com/problems/valid-palindrome/)
*/
public boolean isPalindrome(String s) {
    int start_idx = 0, end_idx = s.length()-1;
    while(start_idx<end_idx)
    {
        char cur_start_c = Character.toLowerCase(s.charAt(start_idx)), cur_end_c=Character.toLowerCase(s.charAt(end_idx));
        if(!Character.isLetterOrDigit(cur_start_c))
            start_idx++;
        else if(!Character.isLetterOrDigit(cur_end_c))
            end_idx--;
        else
        { 
            if(cur_start_c != cur_end_c)
                return false;
            start_idx++;
            end_idx--;
        }
    }
    return true;
}

/*
    25. PROBLEM DESCRIPTION (https://leetcode.com/problems/implement-strstr/)
*/
public int strStr(String haystack, String needle) {
    int len_needle = needle.length();
    for(int i=0;i<=haystack.length() - len_needle;i++)
    {
        String cur_substr = haystack.substring(i,len_needle+i);
        if(cur_substr.equals(needle))
            return i;
    }
    return -1;
}

/*
    26. PROBLEM DESCRIPTION (https://leetcode.com/problems/permutations/)
*/
public List<List<Integer>> permute(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    permute_helper(0, nums, result);
    return result;
}
public void permute_helper(int pos_idx, int nums[], List<List<Integer>> result)
{
    if(pos_idx == nums.length-1)
    {
        ArrayList<Integer> new_lst = new ArrayList<>();
        for(int x:nums)
            new_lst.add(x);
        result.add(new_lst);
    }
    else
    {
        for(int idx=pos_idx; idx<nums.length; idx++)
        {
            swap(nums, pos_idx, idx);
            permute_helper(pos_idx+1, nums, result);
            swap(nums, pos_idx, idx);
        }
    }
}
public void swap(int nums[], int i, int j)
{
    int temp = nums[i];
    nums[i] = nums[j];
    nums[j] = temp;
}

/*
    27. PROBLEM DESCRIPTION (https://leetcode.com/problems/permutations-ii/)
*/
public List<List<Integer>> permuteUnique(int[] nums) {
    Arrays.sort(nums);
    List<List<Integer>> result = new ArrayList<>();
    boolean isplaced[] = new boolean[nums.length];
    permute_helper(0, nums, isplaced, result, new ArrayList<Integer>());
    return result;
}
public void permute_helper(int pos_idx, int[] nums, boolean isplaced[], List<List<Integer>> result, List<Integer> cur_list)
{
    if(pos_idx ==nums.length)
    {
        result.add(new ArrayList(cur_list));
        return;
    }
    for(int i = 0; i<nums.length; i++)
    {
        if (i == 0 || (nums[i]==nums[i-1] && isplaced[i-1])|| nums[i]!=nums[i-1])
        {
            if(isplaced[i])
                continue;
            cur_list.add(nums[i]);
            isplaced[i] = true;
            permute_helper(pos_idx+1, nums, isplaced, result, cur_list);
            cur_list.remove(cur_list.size()-1);
            isplaced[i] = false;
        }
    }
}

/*
    28. PROBLEM DESCRIPTION (https://leetcode.com/problems/multiply-strings/)
*/
public String multiply(String num1, String num2) {
    int idx1 = num1.length()-1, result[] = new int[num1.length()+num2.length()], idx2;
    char[] char_arr1 = num1.toCharArray(), char_arr2 = num2.toCharArray();
    while(idx1>=0)
    {
        idx2 = num2.length()-1;
        while(idx2>=0)
        {
            int c1 = char_arr1[idx1]-'0', c2 = char_arr2[idx2]-'0';
            int product = c1*c2;
            result[idx1+idx2+1] += product;
            result[idx1+idx2] += result[idx1+idx2+1]/10;
            result[idx1+idx2+1] %= 10;
            idx2--;
        }
        idx1--;
    }
    int idx = 0;
    while(idx<result.length-1 && result[idx]==0)
        idx++;
    StringBuffer sb = new StringBuffer();
    for (int i= idx; i<result.length; i++)
    {
        sb.append(String.valueOf(result[i]));
    }
    return sb.toString();
}

/*
    29. PROBLEM DESCRIPTION (http://leetcode.com/problems/generate-parentheses/)
*/
public List<String> generateParenthesis(int n) {
    List<String> result = new ArrayList<>();
    StringBuffer sb = new StringBuffer();
    helper(0, 0, sb, result, 2*n);
    return result;
}
public void helper(int cur_pos, int num_open, StringBuffer sb, List<String> result, int n)
{
    if( cur_pos == n && num_open == 0)
    {
        result.add(sb.toString());
        return;
    }
    if(n-cur_pos > num_open)
    {
        sb.append("(");
        helper(cur_pos+1, num_open+1, sb, result, n);
        sb.deleteCharAt(sb.length()-1);
    }
    if(num_open>0)
    {
        sb.append(")");
        helper(cur_pos+1, num_open-1, sb, result, n);
        sb.deleteCharAt(sb.length()-1);
    }
}

/*
    30. PROBLEM DESCRIPTION (https://leetcode.com/problems/combination-sum/)
*/
public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> cur_list = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        helper(0, candidates, target, cur_list, result);
        return result;
    }
    public void helper(int cur_idx, int[] candidates, int sum_left, List<Integer> cur_list, List<List<Integer>> result)
    {
        if(sum_left == 0)
        {
            result.add(new ArrayList(cur_list));
            return;
        }
        for(int i=cur_idx; i<candidates.length; i++)
        {
            if(candidates[i]>sum_left)
                continue;
            cur_list.add(candidates[i]);
            helper(i, candidates, sum_left-candidates[i], cur_list, result);
            cur_list.remove(cur_list.size()-1);
        }
    }

/*
    31. PROBLEM DESCRIPTION (https://leetcode.com/problems/combination-sum-ii/)
*/
public List<List<Integer>> combinationSum2(int[] candidates, int target) {
    Arrays.sort(candidates);
    List<List<Integer>> result = new ArrayList<>();
    List<Integer> cur_list = new ArrayList<>();
    helper(0, target, candidates, cur_list, result);
    return result;
}
public void helper(int cur_idx, int sum_left, int[] candidates, List<Integer> cur_list, List<List<Integer>> result)
{
    if(sum_left == 0)
    {
        result.add(new ArrayList(cur_list));
        return;
    }
    for(int i=cur_idx; i<candidates.length; i++)
    {
        if(candidates[i]>sum_left)
            break;
        if( i>cur_idx && candidates[i]==candidates[i-1])
            continue;

        cur_list.add(candidates[i]);
        helper(i+1, sum_left-candidates[i], candidates, cur_list, result);
        cur_list.remove(cur_list.size()-1);
    }
}

/*
    32. PROBLEM DESCRIPTION (https://leetcode.com/problems/valid-sudoku/)
*/
public boolean isValidSudoku(char[][] board) {
    HashSet<Character>[] rowflag = new HashSet[9], colflag = new HashSet[9], subboardflag = new HashSet[9];
    for(int idx=0; idx<9; idx++)
    {
        rowflag[idx] = new HashSet();
        colflag[idx] = new HashSet();
        subboardflag[idx] = new HashSet();
    }
    for(int row_idx=0; row_idx<9; row_idx++)
    {
        for(int col_idx=0; col_idx<9; col_idx++)
        {
            char cur_c = board[row_idx][col_idx];
            if(cur_c == '.')
                continue;
            if(!rowflag[row_idx].add(cur_c))
                return false;
            if(!colflag[col_idx].add(cur_c))
                return false;
            if(!subboardflag[(row_idx/3)*3 + col_idx/3].add(cur_c))
                return false;
        }
    }
    return true;
}

/*
    33. PROBLEM DESCRIPTION (https://leetcode.com/problems/sudoku-solver/)
*/
public void solveSudoku(char[][] board) {
    HashSet<Character>[] rowflag = new HashSet[9], colflag = new HashSet[9], subboardflag = new HashSet[9];
    for(int idx=0; idx<9; idx++)
    {
        rowflag[idx] = new HashSet();
        colflag[idx] = new HashSet();
        subboardflag[idx] = new HashSet();
    }
    setboard(rowflag, colflag, subboardflag, board);
    fillboard(rowflag, colflag, subboardflag, board, 0);
}

public boolean fillboard(HashSet<Character> rowflag[], HashSet<Character> colflag[], HashSet<Character> subboardflag[], char[][] board, int cur_idx)
{
    if(cur_idx == 81)
        return true;
    int currow_idx = cur_idx/9, curcol_idx = cur_idx%9;
    char c = board[currow_idx][curcol_idx];
    if( c != '.')
        return fillboard(rowflag, colflag, subboardflag, board, cur_idx+1);
    for(char iter_c='1'; iter_c<='9'; iter_c++)
    {
        if(!rowflag[currow_idx].contains(iter_c) && !colflag[curcol_idx].contains(iter_c) && !subboardflag[(currow_idx/3)*3 + curcol_idx/3].contains(iter_c))
        {
            rowflag[currow_idx].add(iter_c);
            colflag[curcol_idx].add(iter_c);
            subboardflag[(currow_idx/3)*3 + curcol_idx/3].add(iter_c);
            board[currow_idx][curcol_idx] = iter_c;
            if(fillboard(rowflag, colflag, subboardflag, board, cur_idx+1))
                return true;
            rowflag[currow_idx].remove(iter_c);
            colflag[curcol_idx].remove(iter_c);
            subboardflag[(currow_idx/3)*3 + curcol_idx/3].remove(iter_c);
            board[currow_idx][curcol_idx] = '.';
        }
    }
    return false;
}

public void setboard(HashSet<Character>[] rowflag, HashSet<Character>[] colflag, HashSet<Character>[] subboardflag, char[][] board)
{
    for(int row_idx=0; row_idx<9; row_idx++)
    {
        for(int col_idx=0; col_idx<9; col_idx++)
        {
            char cur_c = board[row_idx][col_idx];
            if(cur_c == '.')
                continue;
            rowflag[row_idx].add(cur_c);
            colflag[col_idx].add(cur_c);
            subboardflag[(row_idx/3)*3+ col_idx/3].add(cur_c);
        }
    }
}

/*
    34. PROBLEM DESCRIPTION (https://leetcode.com/problems/3sum/)
*/
public List<List<Integer>> threeSum(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    Arrays.sort(nums);
    for(int i=0; i<nums.length-2; i++)
    {
        if(i>0 && nums[i]==nums[i-1])
            continue;
        int k = nums.length-1;
        for(int j=i+1; j<nums.length-1; j++)
        {
            if(j>=k)
                break;
            if (j>i+1 && nums[j]==nums[j-1])
                continue;
            while(k>j+1 && (nums[i] + nums[j] + nums[k]>0))
                k -= 1;
            if(nums[k]+nums[i]+nums[j] == 0)
                result.add(new ArrayList<>(List.of(nums[i], nums[j], nums[k])));
        }
    }
    return result;
}

/*
    34_2. PROBLEM DESCRIPTION (https://leetcode.com/problems/3sum-closest/)
*/
public int threeSumClosest(int[] nums, int target) {
    Arrays.sort(nums);
    int closest = Integer.MAX_VALUE, min_difference = Integer.MAX_VALUE;
    for(int i=0; i<nums.length-2;i++)
    {
        if (i>0 && nums[i]==nums[i-1])
            continue;
        int k = nums.length-1;
        for(int j=i+1; j<nums.length-1; j++)
        {
            if(j>=k)
                break;
            if(j>i+1 && nums[j]==nums[j-1])
                continue;
            int cur_sum = nums[i]+nums[j];
            while(k>j+1 && cur_sum+nums[k]>target)
                k--;
            cur_sum = nums[i]+nums[j]+nums[k];
            int abs_diff = Math.abs(target-cur_sum);
            //Check currnt val and then next val if present
            if(k>j && min_difference>abs_diff)
            {
                closest = cur_sum;
                min_difference = abs_diff;
            }
            if(k+1<nums.length)
            {
                cur_sum = nums[i]+nums[j]+nums[k+1];
                abs_diff = Math.abs(target-cur_sum);
                if(min_difference>abs_diff)
                {
                    closest = cur_sum;
                    min_difference = abs_diff;
                }
            }
        }
    }
    return closest;
}

/*
    35. PROBLEM DESCRIPTION (https://leetcode.com/problems/letter-combinations-of-a-phone-number/)
*/
String map[] = {"abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
public List<String> letterCombinations(String digits) {
    List<String> result = new ArrayList<>();
    helper(digits, new StringBuffer(), 0, result);
    return result;
}
public void helper(String digits, StringBuffer sb, int idx, List<String> result)
{
    if(digits.length()==idx)
    {
        result.add(sb.toString());
        return;
    }
    char cur_c = digits.charAt(idx); 
    for(char c: map[cur_c-'2'].toCharArray())
    {
        sb.append(c);
        helper(digits, sb, idx+1, result);
        sb.deleteCharAt(sb.length()-1);
    }
}

/*
    36. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-valid-parentheses/)
*/
public int longestValidParentheses(String s) {
    int len= s.length(), dp[] = new int[len+1], cur_max=0, global_max=0;
    char sArr[] = s.toCharArray();
    for(int i=2; i<=len; i++)
    {
        cur_max = 0;
        if(sArr[i-1]==')')
        {
            if(sArr[i-2]=='(')
                cur_max = 2+dp[i-2];
            if((i-2-dp[i-1]!=-1) && sArr[i-2-dp[i-1]]=='(')
                cur_max = Math.max(cur_max, 2+dp[i-2-dp[i-1]]+dp[i-1]);
        }
        dp[i] = cur_max;
        global_max = Math.max(global_max, cur_max);
    }
    return global_max;
}

public int longestValidParentheses(String s) {
    Deque<Integer> stck = new ArrayDeque<>();
    stck.push(-1);
    int len = s.length(), result=0;
    for(int i=0; i<len; i++)
    {
        if(s.charAt(i)=='(')
            stck.push(i);
        else
        {
            stck.pop();
            if(stck.size()==0)
                stck.push(i);
            else
                result = Math.max(result, i-stck.peek());
        }
    }
    return result;
}

/*
    37. PROBLEM DESCRIPTION (https://leetcode.com/problems/decode-ways/)
*/
public int numDecodings(String s) {
    int num_ways_til_prev=1, num_ways_til_now = 1, len = s.length(),temp;
    for(int i=0;i<len;i++)
    {
        temp = num_ways_til_prev;
        num_ways_til_prev = num_ways_til_now;
        if(s.charAt(i)=='0')
            num_ways_til_now = 0;
        if(i>0 && (s.charAt(i-1)=='1' || (s.charAt(i-1)=='2' && s.charAt(i)<'7')))
            num_ways_til_now += temp;
    }
    return num_ways_til_now;
}

/*
    38. PROBLEM DESCRIPTION (https://leetcode.com/problems/sum-of-mutated-array-closest-to-target/)
*/
public int findBestValue(int[] arr, int target) {
    Arrays.sort(arr);
    int cur_sum = 0, cur_total = 0, len = arr.length;
    for(int i=0; i<len; i++)
    {
        cur_total = cur_sum + (len-i)*arr[i];
        if(cur_total > target)
            return (int)(Math.ceil(1.0*target/(len-i) - 0.5));
        target -= arr[i];
    }
    return arr[len-1];
}

public int findBestValue(int[] arr, int target) {
    int lb=1, ub=0, mid;
    for(int x: arr)
        ub = Math.max(x, ub);
    while(lb<ub)
    {
        mid = (lb + ub)/2;
        if(sumhelper(arr, mid) > target)
            ub = mid;
        else
            lb = mid + 1;
    }
    int candidate_lower = target - sumhelper(arr, lb-1), candidate_higher = sumhelper(arr, lb) - target;
    return (candidate_lower<=candidate_higher?lb-1:lb);
}

public int sumhelper(int[] arr, int candidate)
{
    int total = 0;
    for(int x: arr)
        total += Math.min(x, candidate);
    return total;
}

/*
    39. PROBLEM DESCRIPTION (https://leetcode.com/problems/happy-number/)
*/
public boolean isHappy(int n) {
    HashSet<Integer> hset = new HashSet<>();
    int cur_total, modval;
    while(n!=1)
    {
        cur_total = 0;
        while(n>0)
        {
            modval = n%10;
            cur_total += modval*modval;
            n /= 10;
        }
        if(!hset.add(cur_total))
            return false;
        n = cur_total;
    }
    return true;
}

/*
    40. PROBLEM DESCRIPTION (https://leetcode.com/problems/binary-tree-inorder-traversal/)
*/
public List<Integer> inorderTraversal(TreeNode root) {
    List<Integer> result = new ArrayList<>();
    TreeNode cur_node = root;
    Stack<TreeNode> stck = new Stack<>();
    while(true)
    {
        if(cur_node!=null)
        {
            stck.push(cur_node);
            cur_node = cur_node.left;
        }
        else
        {
            if(stck.isEmpty())
                return result;
            cur_node = stck.pop();
            result.add(cur_node.val);
            cur_node = cur_node.right;
        }
    }
}

public List<Integer> inorderTraversal(TreeNode root) {
    List<Integer> result = new ArrayList<>();
    helper(result, root);
    return result;
}
public void helper(List<Integer> result, TreeNode root)
{
    if(root==null)
        return;
    helper(result, root.left);
    result.add(root.val);
    helper(result, root.right);
}

/*
    41. PROBLEM DESCRIPTION (https://leetcode.com/problems/delete-nodes-and-return-forest/)
*/
public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
    List<TreeNode> result = new ArrayList<>();
    HashSet<Integer> hset = new HashSet<>();
    for(int x: to_delete)
        hset.add(x);
    if(!helper(root, hset, result))
        result.add(root);
    return result;
}
public boolean helper(TreeNode root, HashSet<Integer> hset, List<TreeNode> result)
{
    if(root == null)
        return false;
    boolean is_left_deleted = helper(root.left, hset, result);
    boolean is_right_deleted = helper(root.right, hset, result);
    boolean this_node_deleted = hset.contains(root.val);
    
    if(this_node_deleted)
    {
        if(!is_left_deleted && root.left!=null)
            result.add(root.left);
        if(!is_right_deleted && root.right!=null)
            result.add(root.right);
            
    }
    if(is_left_deleted)
        root.left = null;       
    if(is_right_deleted)
        root.right = null;
    return this_node_deleted;
}

/*
    42. PROBLEM DESCRIPTION (https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/)
*/
public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
    if(root==null || root == p || root == q)
        return root;
    TreeNode leftAncestor = lowestCommonAncestor(root.left, p, q), rightAncestor = lowestCommonAncestor(root.right, p, q);
    if(leftAncestor!=null && rightAncestor!=null)
        return root;
    return leftAncestor!=null?leftAncestor:rightAncestor;
}

/*
    43. PROBLEM DESCRIPTION (https://leetcode.com/problems/subarray-sum-equals-k/)
*/
public int subarraySum(int[] nums, int k) {
    int cur_sum = 0, result = 0;
    HashMap<Integer, Integer> hmap = new HashMap<>();
    hmap.put(0,1);
    for(int x:nums)
    {
        cur_sum += x;
        result += hmap.getOrDefault(cur_sum-k,0); 
        hmap.put(cur_sum, hmap.getOrDefault(cur_sum,0)+1);
    }
    return result;
}

/*
    44. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximum-subarray/)
*/
public int maxSubArray(int[] nums) {
    int current_max = 0, result = nums[0];
    for(int x:nums)
    {
        current_max += x;
        result = Math.max(result, current_max);
        current_max = Math.max(0, current_max);
    }
    return result;
}

/*
    45. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-palindromic-substring)
*/
public String longestPalindrome(String s) {
    char[] sArr = s.toCharArray();
    String subresult="", temp;
    int len = s.length(), result = 0;
    for(int i=0; i<len;i++)
    {
        temp = expandFromCenter(sArr, i, i);
        if(temp.length() > subresult.length() )
            subresult = temp;

        temp = expandFromCenter(sArr, i, i+1);
        if(temp.length() > subresult.length() )
            subresult = temp;
    }
    return subresult;
}

public String expandFromCenter(char[] sArr, int left, int right)
{
    int result = 0;
    while(left>-1 && right<sArr.length && sArr[left]==sArr[right])
    {
        result = right-left+1;
        left--;
        right++;
    }
    return new String(sArr, left+1, result);
}

/*
    46. PROBLEM DESCRIPTION (https://leetcode.com/problems/remove-nth-node-from-end-of-list/)
*/
public ListNode removeNthFromEnd(ListNode head, int n) {
    ListNode dummyhead = new ListNode(0, head), slow = dummyhead, fast = dummyhead;
    for(int i=0;i<n;i++)
        fast = fast.next;
    while(fast.next!=null)
    {
        fast = fast.next;
        slow = slow.next;
    }
    slow.next = slow.next.next;
    return dummyhead.next;
}

/*
    47. PROBLEM DESCRIPTION (https://leetcode.com/problems/container-with-most-water/)
*/
public int maxArea(int[] height) {
    int result = 0, left = 0, right = height.length-1;
    while(left<right)
    {
        int current_volume = (right-left)*Math.min(height[right], height[left]);
        result = Math.max(result, current_volume);
        if(height[left]<height[right])
            left++;
        else
            right--;
    }
    return result;
}

/*
    48. PROBLEM DESCRIPTION (https://leetcode.com/problems/sort-colors/)
*/
public void sortColors(int[] nums) {
    int boundary1=0, boundary3=nums.length-1, cur_num, i=0, temp;
    while(i<=boundary3)
    {
        cur_num = nums[i];
        if(cur_num==0)
        {
            temp= nums[i];
            nums[i] = nums[boundary1];
            nums[boundary1++] = temp;
            i++;
        }
        else if(cur_num==1)
        {
            i++;
        }
        else
        {
            temp = nums[i];
            nums[i] = nums[boundary3];
            nums[boundary3--] = temp;
        }
    }
}

/*
    49. PROBLEM DESCRIPTION (https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/)
*/
public int[] searchRange(int[] nums, int target) {
    int left = 0, right = nums.length-1, mid;
    while(left<right)
    {
        mid = (left+right)/2;
        if(nums[mid]>=target)
            right = mid;
        else
            left = mid+1;
    }
    if( left==nums.length || nums[left]!=target)
        return new int[]{-1,-1};
    
    int start_pos = left;
    right=nums.length-1;
    while(left<right)
    {
        mid = (left+right+1)/2;
        if(nums[mid]==target)
            left = mid;
        else
            right = mid-1;
    }
    return new int[]{start_pos, left};
}

/*
    50. PROBLEM DESCRIPTION (https://leetcode.com/problems/copy-list-with-random-pointer/)
*/
public Node copyRandomList(Node head) {
    Node dummyhead = new Node(0);
    addNodes(head);
    set_random_ptr(head);
    reassign_next_ptr(head, dummyhead);
    return dummyhead.next;
}

public void addNodes(Node head)
{
    while(head!=null)
    {
        Node new_node = new Node(head.val);
        new_node.next = head.next;
        head.next = new_node;
        head = new_node.next;
    }
}

public void set_random_ptr(Node head)
{
    while(head!=null)
    {
        Node added_node = head.next;
        if(head.random!=null)
            added_node.random = head.random.next;
        head = added_node.next;
    }
}

public void reassign_next_ptr(Node head, Node dummy_head)
{
    while(head!=null)
    {
        dummy_head.next = head.next;
        head.next = head.next.next;
        head = head.next;
        dummy_head = dummy_head.next;
    }
}

/*
    51. PROBLEM DESCRIPTION (https://leetcode.com/problems/daily-temperatures/)
*/
public int[] dailyTemperatures(int[] temperatures) {
    Stack<Integer> stck = new Stack<>();
    int answer[] = new int[temperatures.length], cur_temp;
    for(int i=temperatures.length-1; i>=0; i--)
    {
        cur_temp = temperatures[i];
        while(!stck.isEmpty() && temperatures[stck.peek()]<=cur_temp)
            stck.pop();
        if(stck.isEmpty())
            answer[i] = 0;
        else
            answer[i] = stck.peek()-i;
        stck.push(i);
    }
    return answer;
}

/*
    52. PROBLEM DESCRIPTION (https://leetcode.com/problems/invert-binary-tree/)
*/
public TreeNode invertTree(TreeNode root) {
    if(root==null)
        return root;
    TreeNode right = invertTree(root.left);
    root.left = invertTree(root.right);
    root.right = right;
    return root;
}

/*
    53. PROBLEM DESCRIPTION (https://leetcode.com/problems/linked-list-cycle/)
*/
public boolean hasCycle(ListNode head) {
    ListNode slow=head, fast=head;
    while(fast!=null && fast.next!=null)
    {
        fast = fast.next.next;
        slow = slow.next;
        if(slow==fast)
            return true;
    }
    return false;
}
/*
    54. PROBLEM DESCRIPTION (https://leetcode.com/problems/linked-list-cycle-ii/)
*/
public ListNode detectCycle(ListNode head) {
    ListNode slow = head, fast = head;
    while(fast!=null && fast.next!=null)
    {
        fast = fast.next.next;
        slow = slow.next;
        if(fast==slow)
            break;
    }
    if(fast==null || fast.next==null)
        return null;
    slow = slow.next;
    int cycle_length = 1;
    while(slow!=fast)
    {
        slow = slow.next;
        cycle_length++;
    }
    fast = head;
    slow = head;
    for(int i=0; i<cycle_length;i++)
        fast = fast.next;
    while(slow!=fast)
    {
        slow = slow.next;
        fast = fast.next;
    }
    return slow;
}

/*
    55. PROBLEM DESCRIPTION (https://leetcode.com/problems/palindrome-linked-list/)
*/
public boolean isPalindrome(ListNode head) {
    ListNode midpoint = head, fast = head, front=head, temp, prev=null;
    while(fast!=null && fast.next!=null)
    {
        fast = fast.next.next;
        midpoint = midpoint.next;
    }
    fast = midpoint;
    while(fast!=null)
    {
        temp = fast.next;
        fast.next = prev;
        prev = fast;
        fast = temp;
    }
    while(prev!=null)
    {
        if(prev.val != front.val)
            return false;
        prev = prev.next;
        front = front.next;
    }
    return true;
}

/*
    56. PROBLEM DESCRIPTION (https://leetcode.com/problems/majority-element/)
*/
public int majorityElement(int[] nums) {
    int cur_max=0, cur_count=0;
    for(int cur_num:nums)
    {
        if(cur_count==0)
        {
            cur_count = 1;
            cur_max = cur_num;
        }
        else if(cur_num==cur_max)
            cur_count++;
        else
            cur_count--;
    }
    return cur_max;
}

/*
    57. PROBLEM DESCRIPTION (https://leetcode.com/problems/kth-largest-element-in-an-array/)
*/
// Heap Technique
public int findKthLargest(int[] nums, int k) {
    PriorityQueue<Integer> pq = new PriorityQueue();
    for(int x : nums)
    {
        pq.add(x);
        if(pq.size()>k)
            pq.poll();
    }
    return pq.poll();
}

// Counting sort
public int findKthLargest(int[] nums, int k) {
    int max_ele = nums[0], min_ele = nums[0], left = k;
    for(int x: nums)
    {
        max_ele = Math.max(max_ele, x);
        min_ele = Math.min(min_ele, x);
    }
    int count[]= new int[max_ele-min_ele+1];
    for(int x: nums)
        count[x-min_ele]++;
    for(int i=max_ele; i>=min_ele; i--)
    {
        left -= count[i-min_ele];
        if(left<=0)
            return i;
    }
    return -1;
}

public int findKthLargest(int[] nums, int k) {
    return quickselect(nums, 0, nums.length-1, k-1);
}

public int quickselect(int nums[], int lb, int ub, int k)
{
    int partition[] = partition(nums, lb, ub);
    int lower = partition[0], same = partition[1];
    if(k<=lower+same && k>lower)
        return nums[lower+same];
    if(k<=lower)
        return quickselect(nums, lb, lower, k);
    if(k>lower+same)
        return quickselect(nums, lower+same+1, ub, k);
    return nums[lower+same];
}

public int[] partition(int nums[], int lb, int ub)
{
    int pivot = nums[ub], same=0, lower=0, temp, i=lb;
    while(i<ub)
    {
        if(nums[i]>pivot)
        {
            temp = nums[lb+lower];
            nums[lb+lower] = nums[i];
            nums[i] = temp;
            if(nums[i]==pivot)
            {
                i--;
                same--;
            }
            lower++;
        }
        else if (nums[i]==pivot)
        {
            temp = nums[lb+lower+same];
            nums[lb+lower+same] = nums[i];
            nums[i] = temp;
            same++;
        }
        i++;
    }
    temp = nums[lb+lower+same];
    nums[lb+lower+same] = nums[ub];
    nums[ub] = temp;
    same++;
    return new int[]{lb+lower-1, same};
}

/*
    58. PROBLEM DESCRIPTION (https://leetcode.com/problems/merge-two-binary-trees/)
*/
public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
    if(root1 == null)
        return root2;
    if(root2 != null)
    {
        root1.val += root2.val;
        root1.left = mergeTrees(root1.left, root2.left);
        root1.right = mergeTrees(root1.right, root2.right);
    }
    return root1;
}

/*
    59. PROBLEM DESCRIPTION (https://leetcode.com/problems/game-of-life/)
*/
int dir[][] = {{1,1},{1,0},{0,1}, {0,-1},{-1,0}, {-1,-1}, {1,-1}, {-1, 1}};
public void gameOfLife(int[][] board) {
    performTransitions(board);
    substituteNextState(board);
}

public void substituteNextState(int[][] board)
{
    int m=board.length, n=board[0].length, cur_status;
    for(int i=0;i<m;i++)
    {
        for(int j=0; j<n;j++)
        {
            cur_status = board[i][j];
            if(cur_status>=2)
                board[i][j] = 0;
            else if(cur_status==-1)
                board[i][j] = 1;
        }
    }
}

public void performTransitions(int[][] board)
{
    int m=board.length, n=board[0].length, count, cur_status;
    for(int i=0; i<m;i++)
    {
        for(int j=0; j<n; j++)
        {
            cur_status = board[i][j];
            count = getCountLiveNeighbors(board, i, j, m, n);
            if(cur_status==1)
            {
                if(count<2)
                    board[i][j] = 2;
                else if(count>3)
                    board[i][j] = 3;
            }
            else
            {
                if(count==3)
                    board[i][j] = -1;
            }
        }
    }
}
public int getCountLiveNeighbors(int[][] board, int row, int col, int m, int n)
{
    int new_row, new_col, result=0;
    for(int[] d: dir)
    {
        new_row = row+d[0];
        new_col = col+d[1];
        if(new_row>-1 && new_row<m && new_col>-1 && new_col<n && board[new_row][new_col]>0)
            result++;
    }
    return result;
}

/*
    60. PROBLEM DESCRIPTION (https://leetcode.com/problems/diameter-of-binary-tree/)
*/
public int diameterOfBinaryTree(TreeNode root) {
    return helper(root)[1];
}
public int[] helper(TreeNode root)
{
    if(root==null)
        return new int[]{0,0};
    int[] count_left = helper(root.left);
    int[] count_right = helper(root.right);
    int result[] = {1+Math.max(count_left[0],count_right[0]) , Math.max(count_left[1], count_right[1])};
    result[1] = Math.max(result[1], count_left[0]+count_right[0]);
    return result;
}

/*
    61. PROBLEM DESCRIPTION (https://leetcode.com/problems/intersection-of-two-linked-lists/)
*/
public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
    ListNode ptr1 = headA, ptr2 = headB;
    int reset_count = 0;
    while(reset_count<3)
    {
        if(ptr1 == null)
        {
            ptr1 = headB;
            reset_count++;
        }
        if(ptr2 == null)
        {
            ptr2 = headA;
            reset_count++;
        }
        if(ptr1==ptr2)
            return ptr1;
        ptr1 = ptr1.next;
        ptr2 = ptr2.next;
    }
    return null;
}

/*
    62. PROBLEM DESCRIPTION (https://leetcode.com/problems/reverse-linked-list/)
*/
public ListNode reverseList(ListNode head) {
    ListNode prev = null, temp;
    while(head!=null)
    {
        temp = head.next;
        head.next = prev;
        prev = head;
        head = temp;
    }
    return prev;
}

/*
    63. PROBLEM DESCRIPTION (https://leetcode.com/problems/house-robber/)
*/
public int rob(int[] nums) {
    int prev = 0, current = nums[0], next;
    for(int i=1; i<nums.length; i++)
    {
        next = Math.max(current, prev+nums[i]);
        prev = current;
        current = next;
    }
    return current;
}

/*
    64. PROBLEM DESCRIPTION (https://leetcode.com/problems/lru-cache/)
*/
class LRUCache {

    class DNode
    {
        int key, value;
        DNode next, prev;
        public DNode(int key, int value)
        {
            this.key = key;
            this.value = value;
            this.next = null;
            this.prev = null;
        }
    }

    DNode head = new DNode(0,0), tail = new DNode(0,0);
    Map<Integer, DNode> cache;
    int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.head.next = this.tail;
        this.tail.prev = this.head;
    }

    public void move_to_front(DNode mynode)
    {
        mynode.prev.next = mynode.next;
        mynode.next.prev = mynode.prev;
        mynode.next = null;
        mynode.prev = null;
        add_to_front(mynode);
    }

    public void add_to_front(DNode mynode)
    {
        mynode.next = this.head.next;
        mynode.prev = this.head;
        this.head.next.prev = mynode;
        this.head.next = mynode;
    }
    
    public int get(int key) {
        if(this.cache.containsKey(key))
        {
            DNode mynode = cache.get(key);
            move_to_front(mynode);
            return mynode.value;
        }
        return -1;
    }

    public void remove_node()
    {
        this.cache.remove(this.tail.prev.key);
        this.tail.prev.prev.next = this.tail;
        this.tail.prev = this.tail.prev.prev;
    }
    
    public void put(int key, int value) {
        if(this.cache.containsKey(key))
        {
            DNode mynode = cache.get(key);
            mynode.value = value;
            move_to_front(mynode);
        }
        else
        {
            if(this.cache.size()==this.capacity)
                remove_node();
            DNode newnode = new DNode(key, value);
            this.cache.put(key, newnode);
            add_to_front(newnode);
        }
    }
}

/*
    65. PROBLEM DESCRIPTION (https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/)
*/
public List<Integer> findDisappearedNumbers(int[] nums) {
    int len = nums.length, index_value;
    for(int i=0;i<len;i++)
    {
        index_value = Math.abs(nums[i])-1;
        if(nums[index_value]>0)
            nums[index_value] = 0 - nums[index_value];
    }
    List<Integer> result = new ArrayList<>();
    for(int i=0; i<len; i++)
    {
        if(nums[i]<0)
            nums[i] = 0-nums[i];
        else
            result.add(i+1);
    }
    return result;
}

/*
    66. PROBLEM DESCRIPTION (https://leetcode.com/problems/target-sum/)
*/
public int findTargetSumWays(int[] nums, int target) {
    int dp_prev[] = new int[2001], len=nums.length, cur_num;
    dp_prev[1000]=1;
    for(int i=0; i<len; i++)
    {
        int dp_next[] = new int[2001];
        cur_num = nums[i];
        for(int j= cur_num; j<=2000;j++)
            dp_next[j] += dp_prev[j-cur_num];
        for(int j= 0; j<=2000-cur_num;j++)
            dp_next[j] += dp_prev[j+cur_num];
        dp_prev = dp_next;
    }
    return dp_prev[target+1000];
}

/*
    67. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximum-depth-of-binary-tree/)
*/
public int maxDepth(TreeNode root) {
    if(root == null)
        return 0;
    return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
}

/*
    68. PROBLEM DESCRIPTION (https://leetcode.com/problems/flatten-binary-tree-to-linked-list/)
*/
public void flatten(TreeNode root) {
    if(root==null)
        return;
    flatten(root.left);
    flatten(root.right);
    TreeNode right = root.right;
    root.right = root.left;
    root.left = null;
    while(root.right!=null)
        root = root.right;
    root.right = right;
}

/*
    69. PROBLEM DESCRIPTION (https://leetcode.com/problems/subsets/)
*/
public List<List<Integer>> subsets(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    helper(nums, 0, new ArrayList<Integer>(), result);
    return result;
}

public void helper(int[] nums, int index, List<Integer> cur_list, List<List<Integer>> result)
{
    if(index == nums.length)
    {
        result.add(new ArrayList(cur_list));
        return;
    }
    helper(nums, index+1, cur_list, result);
    cur_list.add(nums[index]);
    helper(nums, index+1, cur_list, result);
    cur_list.remove(cur_list.size()-1);
}


/*
    70. PROBLEM DESCRIPTION (https://leetcode.com/problems/symmetric-tree/)
*/
public boolean isSymmetric(TreeNode root) {
    return helper(root.left, root.right);
}
public boolean helper(TreeNode left, TreeNode right)
{
    if(left==null ^ right==null)
        return false;
    if(left==null)
        return true;
    if(left.val != right.val)
        return false;
    return helper(left.right, right.left) && helper(left.left, right.right);
}

/*
    71. PROBLEM DESCRIPTION (https://leetcode.com/problems/subsets-ii/)
*/
public List<List<Integer>> subsetsWithDup(int[] nums) {
    Arrays.sort(nums);
    List<List<Integer>> result = new ArrayList<>();
    boolean isplaced[] = new boolean[nums.length];
    helper(nums, 0, isplaced, new ArrayList<Integer>(), result);
    return result; 
}
public void helper(int[] nums, int index, boolean isplaced[], List<Integer> cur_list, List<List<Integer>> result)
{
    if(index == nums.length)
    {
        result.add(new ArrayList(cur_list));
        return;
    }
    helper(nums, index+1, isplaced, cur_list, result);
    if(index==0 || (nums[index]!=nums[index-1] || isplaced[index-1]))
    {
        isplaced[index] = true;
        cur_list.add(nums[index]);
        helper(nums, index+1, isplaced, cur_list, result);
        cur_list.remove(cur_list.size()-1);
        isplaced[index] = false;
    }
}

/*
    72. PROBLEM DESCRIPTION (https://leetcode.com/problems/jump-game/)
*/
public boolean canJump(int[] nums) {
    int len = nums.length-1, index = 0, max_reach=0;
    while(index<=max_reach)
    {
        max_reach = Math.max(max_reach, nums[index]+index);
        if(max_reach>=len)
            break;
        index++;
    }
    return max_reach>=len;
}

/*
    73. PROBLEM DESCRIPTION (https://leetcode.com/problems/group-anagrams/)
*/
public List<List<String>> groupAnagrams(String[] strs) {
    HashMap<String, List<String>> hmap = new HashMap<>();
    for(String s: strs)
    {
        char sArr[] = s.toCharArray();
        Arrays.sort(sArr);
        String hashcode = new String(sArr);
        if(!hmap.containsKey(hashcode))
            hmap.put(hashcode, new ArrayList<>());
        hmap.get(hashcode).add(s);
    }
    return new ArrayList<>(hmap.values());
}

/*
    74. PROBLEM DESCRIPTION (https://leetcode.com/problems/unique-paths/)
*/
public int uniquePaths(int m, int n) {
    int dp[] = new int[n];
    dp[0] = 1;
    for(int i=0; i<m; i++)
        for(int j=1; j<n; j++)
            dp[j] += dp[j-1];
    return dp[n-1];
}

/*
    75. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-path-sum/)
*/
public int minPathSum(int[][] grid) {
    int m = grid.length, n = grid[0].length, dp[] = grid[0];
    for(int i=1;i<n;i++)
        dp[i] += dp[i-1];
    for(int i=1; i<m; i++)
    {
        dp[0] += grid[i][0];
        for(int j=1; j<n; j++)
            dp[j] = Math.min(dp[j-1], dp[j])+grid[i][j];
    }
    return dp[n-1];
}

/*
    76. PROBLEM DESCRIPTION (https://leetcode.com/problems/binary-tree-level-order-traversal/)
*/
public List<List<Integer>> levelOrder(TreeNode root) {
    record Pair<T>(T node, int level){}
    List<List<Integer>> result= new ArrayList<>();
    if(root==null)
        return result;
    Deque<Pair<TreeNode>> myqueue = new ArrayDeque();
    myqueue.add(new Pair(root, 0));
    while(!myqueue.isEmpty())
    {
        Pair<TreeNode> popped_pair = myqueue.pollFirst();
        TreeNode popped_node = popped_pair.node();
        int level = popped_pair.level();
        if(popped_node.left!=null)
            myqueue.offerLast(new Pair(popped_node.left, level+1));
        if(popped_node.right!=null)
            myqueue.offerLast(new Pair(popped_node.right, level+1));
        if(level==result.size())
            result.add(new ArrayList<>());
        result.get(level).add(popped_node.val);
    }
    return result;
}

/*
    77. PROBLEM DESCRIPTION (https://leetcode.com/problems/validate-binary-search-tree/)
*/
public boolean isValidBST(TreeNode root) {
    return helper(root, null, null);
}

public boolean helper(TreeNode root, Integer lb, Integer ub)
{
    if(root==null)
        return true;
    if((lb!=null && root.val<=lb) || (ub!=null && root.val>=ub))
        return false;
    return helper(root.left, lb, root.val) && helper(root.right, root.val, ub);
}

/*
    78. PROBLEM DESCRIPTION (https://leetcode.com/problems/word-search/)
*/
public boolean exist(char[][] board, String word) {
    int m=board.length, n=board[0].length;
    char[] wordArr = word.toCharArray();
    for(int i=0; i<m; i++)
        for(int j=0; j<n; j++)
            if(helper(board, wordArr, i, j, 0, m, n))
                return true;
    return false;
}
public boolean helper(char[][] board, char[] word, int row, int col, int word_idx, int m, int n)
{
    if(word_idx==word.length)
        return true;
    if(row<0 || row>=m || col<0 || col>=n || board[row][col]!=word[word_idx])
        return false;
    char temp = board[row][col];
    board[row][col] = '#';
    boolean isfound = helper(board, word, row-1, col, word_idx+1, m, n)
        || helper(board, word, row+1, col, word_idx+1, m, n)
        || helper(board, word, row, col-1, word_idx+1, m, n)
        || helper(board, word, row, col+1, word_idx+1, m, n);
    board[row][col] = temp;
    return isfound;
}

/*
    79. PROBLEM DESCRIPTION (https://leetcode.com/problems/contains-duplicate/)
*/
public boolean containsDuplicate(int[] nums) {
    HashSet<Integer> hset = new HashSet<>();
    for(int x: nums)
    {
        if(!hset.add(x))
            return true;
    }
    return false;
}

/*
    80. PROBLEM DESCRIPTION (https://leetcode.com/problems/count-primes/)
*/
public int countPrimes(int n) {
    if(n<3)
        return 0;
    boolean is_prime[] = new boolean[n];
    Arrays.fill(is_prime, true);
    is_prime[0] = is_prime[1] = false;
    int max_limit = (int)(Math.pow(n, 0.5))+1, result=0;
    for(int i=2; i<max_limit; i++)
    {
        if(is_prime[i])
        {
            for(int j=i*i; j<n; j+=i)
                is_prime[j] = false;
        }
    }
    for(boolean x:is_prime)
        result += (x?1:0);
    return result;
}

/*
    81. PROBLEM DESCRIPTION (https://leetcode.com/problems/number-of-islands/)
*/
public int numIslands(char[][] grid) {
    int result = 0, m=grid.length, n=grid[0].length;
    for(int i=0;i<m;i++)
    {
        for(int j=0;j<n;j++)
        {
            if(grid[i][j]=='1')
            {
                helper(grid, i, j, m, n);
                result++;
            }
        }
    }
    return result;
}
public void helper(char[][] grid, int row, int col, int m, int n)
{
    if(row<0 || row>=m || col<0 || col>=n || grid[row][col]!='1')
        return;
    grid[row][col]='#';
    helper(grid, row+1, col, m, n);
    helper(grid, row-1, col, m, n);
    helper(grid, row, col+1, m, n);
    helper(grid, row, col-1, m, n);
}

/*
    82. PROBLEM DESCRIPTION (https://leetcode.com/problems/find-peak-element/)
*/
public int findPeakElement(int[] nums) {
    int left=0, right=nums.length-1, mid;
    while(left<right)
    {
        mid = (left+right)/2;
        if(nums[mid]>nums[mid+1])
            right = mid;
        else
            left = mid+1;
    }
    return left;
}

/*
    83. PROBLEM DESCRIPTION (https://leetcode.com/problems/fizz-buzz/)
*/
public List<String> fizzBuzz(int n) {
    List<String> result = new ArrayList<>();
    for(int iter=1; iter<=n; iter++)
    {
        StringBuffer sb = new StringBuffer();
        if(iter%3==0)
            sb.append("Fizz");
        if(iter%5==0)
            sb.append("Buzz");
        if(sb.length()==0)
            result.add(String.valueOf(iter));
        else
            result.add(sb.toString());
    }
    return result;
}

/*
    84. PROBLEM DESCRIPTION (https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/)
*/
public int kthSmallest(int[][] matrix, int k) {
    int n = matrix.length;
    int lb=matrix[0][0], ub=matrix[n-1][n-1], mid, count_elements_less_equal;
    while(lb<=ub)
    {
        mid = (lb+ub)/2;
        count_elements_less_equal = get_rank(matrix, mid);
        if(k<=count_elements_less_equal)
            ub = mid-1;
        else
            lb = mid+1;
    }
    return lb;
}
public int get_rank(int[][] matrix, int cur_num)
{
    int result = 0 , n = matrix.length;
    int col_index = n-1;
    for(int i=0; i<n;i++)
    {
        while(col_index>-1 && matrix[i][col_index]>cur_num)
            col_index--;
        result += col_index+1;
    }
    return result;
}

/*
    85. PROBLEM DESCRIPTION (https://leetcode.com/problems/odd-even-linked-list/)
*/
public ListNode oddEvenList(ListNode head) {
    ListNode evenhead = new ListNode(), iter = head, oddhead = new ListNode();
    ListNode evenhead_cpy = evenhead;
    boolean iseven = false;
    while(iter!=null)
    {
        if(!iseven)
        {
            oddhead.next = iter;
            oddhead = oddhead.next;
        }
        else
        {
            evenhead.next = iter;
            evenhead = evenhead.next;
        }
        iseven = !iseven;
        iter = iter.next;
    }
    evenhead.next = null;
    oddhead.next = evenhead_cpy.next;
    return head;
}

/*
    86. PROBLEM DESCRIPTION (https://leetcode.com/problems/find-the-duplicate-number/)
*/
public int findDuplicate(int[] nums) {
    int slow = nums[0], fast = nums[0];
    while(true)
    {
        slow = nums[slow];
        fast = nums[nums[fast]];
        if(slow == fast)
            break;
    }
    slow = nums[0];
    while(slow!=fast)
    {
        slow = nums[slow];
        fast = nums[fast];
    }
    return slow;
}

/*
    87. PROBLEM DESCRIPTION (https://leetcode.com/problems/valid-anagram/)
*/
public boolean isAnagram(String s, String t) {
    char sArr[] = s.toCharArray(), tArr[] = t.toCharArray();
    Arrays.sort(sArr);
    Arrays.sort(tArr);
    return (new String(sArr)).equals(new String(tArr));
}

/*
    88. PROBLEM DESCRIPTION (https://leetcode.com/problems/product-of-array-except-self/)
*/
public int[] productExceptSelf(int[] nums) {
    int n = nums.length, cur_prod = 1;
    int result[] = new int[n];
    for(int i=0; i<n; i++)
    {
        result[i] = cur_prod;
        cur_prod *= nums[i];
    }
    cur_prod = 1;
    for(int i=n-1; i>=0; i--)
    {
        result[i] *= cur_prod;
        cur_prod *=nums[i];
    }
    return result;
}

/*
    89. PROBLEM DESCRIPTION (https://leetcode.com/problems/factorial-trailing-zeroes/)
*/
public int trailingZeroes(int n) {
    int result = 0;
    while(n>0)
    {
        n /= 5;
        result += n;
    }
    return result;
}

/*
    90. PROBLEM DESCRIPTION (https://leetcode.com/problems/basic-calculator-ii/)
*/
public int calculate(String s) {
    int cur_num = 0;
    char op = '+';
    Stack<Integer> operand_stck = new Stack<>();
    s += "+";
    for(char c: s.toCharArray())
    {
        if(c == ' ')
            continue;
        if(Character.isDigit(c))
        {
            cur_num = cur_num*10 + (c-'0');
            continue;
        }
        if(op == '+')
            operand_stck.add(cur_num);
        else if (op == '-')
            operand_stck.add(0-cur_num);
        else if (op == '*')
            operand_stck.add(operand_stck.pop() * cur_num);
        else
            operand_stck.add(operand_stck.pop() / cur_num);
        op = c;
        cur_num = 0;
    }
    int result = 0;
    while(!operand_stck.isEmpty())
        result += operand_stck.pop();
    return result+cur_num;
}

/*
    91. PROBLEM DESCRIPTION (https://leetcode.com/problems/search-a-2d-matrix-ii/)
*/
public boolean searchMatrix(int[][] matrix, int target) {
    int m=matrix.length, n=matrix[0].length;
    int row_idx=0, col_idx=n-1, cur_num;
    while(row_idx<m && col_idx>=0)
    {
        cur_num = matrix[row_idx][col_idx];
        if(cur_num>target)
            col_idx--;
        else if(cur_num<target)
            row_idx++;
        else
            return true;
    }
    return false;
}

/*
    92. PROBLEM DESCRIPTION (https://leetcode.com/problems/delete-node-in-a-linked-list/)
*/
public void deleteNode(ListNode node) {
    node.val = node.next.val;
    node.next = node.next.next;
}

/*
    93. PROBLEM DESCRIPTION (https://leetcode.com/problems/course-schedule/)
*/
public boolean canFinish(int numCourses, int[][] prerequisites) {
    HashMap<Integer, List<Integer>> hmap = new HashMap<>();
    for(int prereq[]: prerequisites)
    {
        if(!hmap.containsKey(prereq[1]))
            hmap.put(prereq[1], new ArrayList<>());
        hmap.get(prereq[1]).add(prereq[0]);
    }
    boolean is_global_visited[] = new boolean[numCourses], is_local_visited[] = new boolean[numCourses];
    for(int i=0; i<numCourses; i++)
    {
        if(!topologicalSort(i, hmap, is_global_visited, is_local_visited))
            return false;
    }
    return true;
}

public boolean topologicalSort(int course_num, HashMap<Integer, List<Integer>> hmap, boolean global_visited[], boolean local_visited[])
{
    if(global_visited[course_num])
        return true;
    local_visited[course_num] = true;
    global_visited[course_num] = true;
    for(Integer v: hmap.getOrDefault(course_num, new ArrayList<>()))
    {
        if(local_visited[v])
            return false;
        if(!topologicalSort(v, hmap, global_visited, local_visited))
            return false;
    }
    local_visited[course_num] = false;
    return true;
}

/*
    94. PROBLEM DESCRIPTION (https://leetcode.com/problems/surrounded-regions/)
*/
public void solve(char[][] board) {
    int m = board.length, n = board[0].length;
    for(int i=0; i<m;i++)
    {
        surround_region(board, i, 0, m, n);
        surround_region(board, i, n-1, m, n);
    }
    for(int j=1; j<n-1; j++)
    {
        surround_region(board, 0, j, m, n);
        surround_region(board, m-1, j, m, n);
    }
    update_board(board, m, n);
}
public void surround_region(char[][] board, int row, int col, int m, int n)
{
    if(row>-1 && col>-1 && row<m && col<n && board[row][col]=='O')
    {
        board[row][col] = 'Y';
        surround_region(board, row+1, col, m, n);
        surround_region(board, row-1, col, m, n);
        surround_region(board, row, col+1, m, n);
        surround_region(board, row, col-1, m, n);
    }
}
public void update_board(char[][] board, int m, int n)
{
    char cur_val;
    for(int i=0; i<m;i++)
    {
        for(int j=0; j<n; j++)
        {
            cur_val = board[i][j];
            if(cur_val == 'O')
                board[i][j] = 'X';
            else if(cur_val == 'Y')
                board[i][j] = 'O';
        }
    }
}

/*
    95. PROBLEM DESCRIPTION (https://leetcode.com/problems/number-of-1-bits/)
*/
public int hammingWeight(int n) {
    int result = 0;
    while(n>0)
    {
        n = n & (n-1);
        result++;
    }
    return result;
}

/*
    96. PROBLEM DESCRIPTION (https://leetcode.com/problems/excel-sheet-column-number/)
*/
public int titleToNumber(String columnTitle) {
    int result=0;
    for(char c: columnTitle.toCharArray())
        result = result*26 + (c-'A'+1);
    return result;
}

/*
    97. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximum-product-subarray/)
*/
public int maxProduct(int[] nums) {
    int max_positive=1, least_negative = 1, result = nums[0], temp;
    for(int x: nums)
    {
        temp = Math.max(least_negative*x,Math.max(max_positive*x, x));
        least_negative = Math.min(max_positive*x ,Math.min(least_negative*x, x));
        max_positive = temp;
        result = Math.max(result, max_positive);
    }
    return result;
}

/*
    98. PROBLEM DESCRIPTION (https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/)
*/
public TreeNode sortedArrayToBST(int[] nums) {
    return helper(nums, 0, nums.length-1);
}
public TreeNode helper(int[] nums, int lb, int ub)
{
    if(lb>ub)
        return null;
    int mid = (lb+ub)/2;
    TreeNode root = new TreeNode(nums[mid]);
    root.left = helper(nums, lb, mid-1);
    root.right = helper(nums, mid+1, ub);
    return root;
}
/*
    99. PROBLEM DESCRIPTION (https://leetcode.com/problems/middle-of-the-linked-list/)
*/
public ListNode middleNode(ListNode head) {
    ListNode slow = head, fast = head;
    while(fast!=null && fast.next!=null)
    {
        slow = slow.next;
        fast = fast.next.next;
    }
    return slow;
}

/*
    100. PROBLEM DESCRIPTION (https://leetcode.com/problems/move-zeroes/)
*/
public void moveZeroes(int[] nums) {
    int non_zero_index = 0, n = nums.length;
    for(int i=0; i<n; i++)
        if(nums[i]!=0)
            nums[non_zero_index++] = nums[i];
    Arrays.fill(nums, non_zero_index, n, 0);
}

/*
    101. PROBLEM DESCRIPTION (https://leetcode.com/problems/contiguous-array/)
*/
public int findMaxLength(int[] nums) {
    int n = nums.length, cur_num = 0,result = 0;
    HashMap<Integer, Integer> hmap = new HashMap<>();
    hmap.put(0,-1);
    for(int i=0; i<n; i++)
    {
        cur_num += (nums[i]==1?1:-1);
        if(!hmap.containsKey(cur_num))
            hmap.put(cur_num, i);
        else
            result = Math.max(result, i - hmap.get(cur_num));
    }
    return result;
}

/*
    102. PROBLEM DESCRIPTION (https://leetcode.com/problems/n-queens/)
*/
public List<List<String>> solveNQueens(int n) {
    boolean[] col_visited = new boolean[n], diag1_visited= new boolean[2*n-1], diag2_visited = new boolean[2*n-1];
    char[][] board = new char[n][n];
    List<List<String>> result = new ArrayList<>();
    for(int i=0; i<n; i++)
        Arrays.fill(board[i], '.');
    helper(0,col_visited, diag1_visited, diag2_visited, board, n, result);
    return result;
}
public void helper(int row, boolean col_visited[], boolean diag1_visited[], boolean diag2_visited[], char[][] board, int n, List<List<String>> result)
{
    if(row==n)
    {
        List<String> cur_result = new ArrayList<>();
        String cur_string;
        for(int i=0;i<n;i++)
        {
            cur_string = new String(board[i]);
            cur_result.add(cur_string);
        }
        result.add(cur_result);
        return;
    }
    for(int col_cand=0; col_cand<n; col_cand++)
    {
        if(col_visited[col_cand] || diag1_visited[row+col_cand] || diag2_visited[row-col_cand+n-1])
            continue;
        col_visited[col_cand] = true;
        diag1_visited[row+col_cand] = true;
        diag2_visited[row-col_cand+n-1] = true;
        board[row][col_cand] = 'Q';
        helper(row+1, col_visited, diag1_visited, diag2_visited, board, n, result);
        col_visited[col_cand] = false;
        diag1_visited[row+col_cand] = false;
        diag2_visited[row-col_cand+n-1] = false;
        board[row][col_cand] = '.';
    }
}

/*
    103. PROBLEM DESCRIPTION (https://leetcode.com/problems/backspace-string-compare/)
*/
public boolean backspaceCompare(String s, String t) {
    StringBuffer sb_s = new StringBuffer(), sb_t = new StringBuffer();
    int index1 = s.length()-1, index2 = t.length()-1, num_backspaces1=0, num_backspaces2=0;
    while(index1>-1 || index2>-1)
    {
        Character cur_c1 = index1>-1?s.charAt(index1):null,  cur_c2=index2>-1?t.charAt(index2):null;
        if(cur_c1!=null && cur_c1 == '#')
        {
            num_backspaces1+=1;
            index1--;
        }
        else if(cur_c2!=null && cur_c2 == '#')
        {
            num_backspaces2+=1;
            index2--;
        }
        else if(num_backspaces1>0)
        {
            index1--;
            num_backspaces1--;
        }
        else if(num_backspaces2>0)
        {
            index2 --;
            num_backspaces2--;
        }
        else
        {
            if(cur_c1!=cur_c2)
                return false;
            index1 -= 1;
            index2 -= 1;
        }
    }
    return true;
}

/*
    104. PROBLEM DESCRIPTION (https://leetcode.com/problems/last-stone-weight/)
*/
public int lastStoneWeight(int[] stones) {
    PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
    for(int x: stones)
        pq.offer(x);
    while(pq.size()>1)
    {
        int popped1 = pq.poll(), popped2 = pq.poll();
        if(popped1!=popped2)
            pq.offer(popped1-popped2);
    }
    return pq.size()==0?0:pq.poll();
}

/*
    105. PROBLEM DESCRIPTION (http://leetcode.com/problems/convert-bst-to-greater-tree/)
*/
public TreeNode convertBST(TreeNode root) {
    helper(root, 0);
    return root;
}
public int helper(TreeNode root, int sum_from_parent)
{
    if(root==null)
        return sum_from_parent;
    int rightsum = helper(root.right, sum_from_parent);
    root.val += rightsum;
    int leftsum = helper(root.left, root.val);
    return leftsum;
}

/*
    106. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-depth-of-binary-tree/)
*/
public int minDepth(TreeNode root) {
    if(root == null)
        return 0;
    record Pair<T>(TreeNode node, int depth){}
    Deque<Pair> myqueue = new ArrayDeque<>();
    myqueue.offerLast(new Pair<TreeNode>(root, 1));
    while(!myqueue.isEmpty())
    {
        Pair<TreeNode> popped_pair = myqueue.pollFirst();
        TreeNode popped_node = popped_pair.node();
        int depth = popped_pair.depth();
        if(popped_node.left==null && popped_node.right==null)
            return depth;
        if(popped_node.left!=null)
            myqueue.offerLast(new Pair<TreeNode>(popped_node.left, depth+1));
        if(popped_node.right!=null)
            myqueue.offerLast(new Pair<TreeNode>(popped_node.right, depth+1));
    }
    return -1;
}

/*
    107. PROBLEM DESCRIPTION (https://leetcode.com/problems/reorder-list/)
*/
public void reorderList(ListNode head) {
    ListNode slow = head, fast = head, prev, temp;
    while(fast!=null && fast.next!=null)
    {
        slow = slow.next;
        fast = fast.next.next;
    }
    prev = slow;
    fast = slow;
    slow = slow.next;
    prev.next = null;
    while(slow!=null)
    {
        temp = slow.next;
        slow.next = prev;
        prev = slow;
        slow = temp;
    }
    
    slow = head;
    while(prev!=fast)
    {
        temp = slow.next;
        slow.next = prev;
        prev = prev.next;
        slow.next.next = temp;
        slow = temp;
    }
}

/*
    108. PROBLEM DESCRIPTION (https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/)
*/
public TreeNode bstFromPreorder(int[] preorder) {
    return helper(preorder, 0, preorder.length-1);
}
public TreeNode helper(int[] preorder, int lb, int ub)
{
    if(lb>ub)
        return null;
    int cur_num = preorder[lb], inflection_point=lb+1;
    TreeNode root = new TreeNode(cur_num);
    while(inflection_point<=ub && preorder[inflection_point]<cur_num)
        inflection_point++;
    root.left = helper(preorder, lb+1, inflection_point-1);
    root.right = helper(preorder, inflection_point, ub);
    return root;
}

/*
    109. PROBLEM DESCRIPTION (https://leetcode.com/problems/is-subsequence/)
*/
public boolean isSubsequence(String s, String t) {
    int s_index=0, s_len=s.length(), t_index=0, t_len=t.length();
    char cur_s, cur_t;
    while(s_index<s_len && t_index<t_len)
    {
        cur_s = s.charAt(s_index);
        cur_t = t.charAt(t_index);
        if(cur_s == cur_t)
            s_index+=1;
        t_index++;
    }
    return s_index == s_len;
}

/*
    110. PROBLEM DESCRIPTION (https://leetcode.com/problems/detect-capital/)
*/
public boolean detectCapitalUse(String word) {
    return word.matches("([A-Z]*)|(.[a-z]*)");
}

/*
    111. PROBLEM DESCRIPTION (https://leetcode.com/problems/sort-list/)
*/
public ListNode sortList(ListNode head) {
    if(head==null || head.next == null)
        return head;
    ListNode slow=head, fast = head;
    while(fast.next!=null && fast.next.next!=null)
    {
        slow = slow.next;
        fast = fast.next.next;
    }
    fast = slow.next;
    slow.next = null;
    ListNode sortedleft =  sortList(head);
    ListNode sortedright = sortList(fast);
    return mergehelper(sortedleft, sortedright);
}
public ListNode mergehelper(ListNode head1, ListNode head2)
{
    ListNode dummyhead = new ListNode();
    ListNode temp = dummyhead;
    while(head1!=null && head2!=null)
    {
        if(head1.val<head2.val)
        {
            temp.next = head1;
            head1 = head1.next;
        }
        else
        {
            temp.next = head2;
            head2 = head2.next;
        }
        temp = temp.next;
    }
    if(head1==null)
        temp.next = head2;
    else
        temp.next = head1;
    return dummyhead.next;
}

/*
    112. PROBLEM DESCRIPTION (https://leetcode.com/problems/pascals-triangle/)
*/
public List<List<Integer>> generate(int numRows) {
    List<List<Integer>> result = new ArrayList<>();
    List<Integer> prev_row,cur_row;
    result.add(new ArrayList<>(Arrays.asList(1)));
    for(int i=2; i<=numRows; i++)
    {
        prev_row = result.get(result.size()-1);
        cur_row = new ArrayList<>();
        cur_row.add(1);
        for(int j=0; j<i-2; j++)
            cur_row.add(prev_row.get(j)+ prev_row.get(j+1));
        cur_row.add(1);
        result.add(cur_row);
    }
    return result;
}

/*
    113. PROBLEM DESCRIPTION (https://leetcode.com/problems/house-robber-ii/)
*/
public int rob(int[] nums) {
    int n = nums.length;
    if(n==1)
        return nums[0];
    return Math.max(helper(nums, 0, n-2), helper(nums, 1, n-1));
}
public int helper(int nums[], int lb, int ub)
{
    int prev_total = 0, cur_total = 0, temp;
    for(int i=lb; i<=ub; i++)
    {
        temp = Math.max(prev_total+nums[i], cur_total);
        prev_total = cur_total;
        cur_total = temp;
    }
    return cur_total;
}

/*
    114. PROBLEM DESCRIPTION (https://leetcode.com/problems/flipping-an-image/)
*/
public int[][] flipAndInvertImage(int[][] image) {
    int n = image.length;
    for(int i=0; i<n; i++)
    {
        for(int j=0; j<n/2; j++)
        {
            int temp = image[i][j];
            image[i][j] = 1-image[i][n-1-j];
            image[i][n-1-j] = 1-temp;
        }
        if(n%2==1)
            image[i][n/2] = 1-image[i][n/2];
    }
    return image;
}

/*
    115. PROBLEM DESCRIPTION (https://leetcode.com/problems/lexicographical-numbers/)
*/
public List<Integer> lexicalOrder(int n) {
    List<Integer> result = new ArrayList<>();
    int cur_num = 1;
    for(int i=0; i<n; i++)
    {
        result.add(cur_num);
        if(cur_num*10<=n)
            cur_num *= 10;
        else
        {
            while(cur_num%10==9 || cur_num+1>n)
                cur_num /= 10;
            cur_num++;
        }
    }
    return result;
}

/*
    116. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximal-square/)
*/
public int maximalSquare(char[][] matrix) {
    int m=matrix.length, n=matrix[0].length, result = 0, popped_idx, width;
    int height[] = new int[n+1];
    Stack<Integer> stck;
    char cur_num;
    for(int i=0; i<m; i++)
    {
        stck = new Stack<>();
        for(int j=0;j<=n;j++)
        {
            cur_num = j==n?0:matrix[i][j];
            if(cur_num=='1')
                height[j]+=1;
            else
                height[j]=0;
            while(!stck.isEmpty() &&  height[j]<=height[stck.peek()])
            {
                popped_idx = stck.pop();
                width = j-1-(stck.isEmpty()?-1:stck.peek());
                result = Math.max(result, Math.min(height[popped_idx], width));
            }
            stck.push(j);
        }
    }
    return result*result; 
}

public int maximalSquare(char[][] matrix) {
    int m=matrix.length, n=matrix[0].length, result = 0;
    int dp_prev[] = new int[n], dp_cur[];
    char cur_num;
    for(int i=0; i<m; i++)
    {
        dp_cur = new int[n];
        dp_cur[0] = matrix[i][0]-'0';
        result = Math.max(result, dp_cur[0]);
        for(int j=1;j<n;j++)
        {
            cur_num = matrix[i][j];
            if(cur_num=='1')
            {
                dp_cur[j] = 1+Math.min(dp_cur[j-1], Math.min(dp_prev[j], dp_prev[j-1]));
                result = Math.max(result, dp_cur[j]);
            }
            else
                dp_cur[j] = 0;
        }
        dp_prev = dp_cur;
    }
    return result*result; 
}

/*
    117. PROBLEM DESCRIPTION (https://leetcode.com/problems/jewels-and-stones/)
*/
public int numJewelsInStones(String jewels, String stones) {
    HashSet<Character> jewelset = new HashSet<>();
    for(char x: jewels.toCharArray())
        jewelset.add(x);
    int result = 0;
    for(char x:stones.toCharArray())
    {
        if(jewelset.contains(x))
            result++;
    }
    return result;
}

/*
    118. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/)
*/
public int findMinArrowShots(int[][] points) {
    Arrays.sort(points, (a,b)->(Integer.compare(a[0], b[0])));
    int cur_min_reach = points[0][1], result = 1;
    for(int[] p:points)
    {
        if(cur_min_reach<p[0])
        {
            cur_min_reach = p[1];
            result++;
        }
        else
            cur_min_reach = Math.min(cur_min_reach, p[1]);
    }
    return result;
}

/*
    119. PROBLEM DESCRIPTION (https://leetcode.com/problems/132-pattern/)
*/
public boolean find132pattern(int[] nums) {
    Stack<Integer> stck = new Stack<>();
    int min[] = new int[nums.length], n= nums.length;
    min[0] = nums[0];
    for(int i=1; i<n; i++)
        min[i] = Math.min(min[i-1], nums[i]);
    for(int i=nums.length-1; i>=0; i--)
    {
        int cur_num = nums[i];
        while(!stck.isEmpty() && min[i]>=nums[stck.peek()])
        {
            stck.pop();
        }
        // System.out.println(i+" "+cur_num);
        if(!stck.isEmpty() && cur_num>nums[stck.peek()] && cur_num>min[i])
            return true;
            
        stck.push(i);
    }
    return false;
}

/*
    120. PROBLEM DESCRIPTION (https://leetcode.com/problems/lemonade-change/)
*/
public boolean lemonadeChange(int[] bills) {
    int num_5=0, num_10=0;
    for(int x: bills)
    {
        if(x==5)
            num_5++;
        else if(x==10)
        {
            num_10++;
            num_5--;
        }
        else
        {
            if(num_10>0)
                num_10--;
            else
                num_5-=2;
            num_5--;
        }
        if(num_5<0)
            return false;
    }
    return true;
}

/*
    121. PROBLEM DESCRIPTION (https://leetcode.com/problems/valid-parenthesis-string/)
*/
public boolean checkValidString(String s) {
    int max_open=0, min_open=0;
    for(char c:s.toCharArray())
    {
        if(c=='(')
        {
            max_open++;
            min_open++;
        }
        else if(c==')')
        {
            max_open--;
            min_open--;
        }
        else
        {
            max_open++;
            min_open--;
        }
        if(max_open<0)
            return false;
        min_open = Math.max(min_open, 0);
    }
    return min_open==0;
}

/*
    122. PROBLEM DESCRIPTION (https://leetcode.com/problems/arranging-coins/)
*/
public int arrangeCoins(int n) {
    int lb = 1, ub = (int)Math.sqrt(2.0*n)+1, mid;
    long total;
    while(lb<=ub)
    {
        mid = lb+(ub-lb)/2;
        total = (long)mid*(mid+1)/2;
        if(total<=n)
            lb = mid+1;
        else
            ub = mid-1;
    }
    return ub;
}

/*
    123. PROBLEM DESCRIPTION (https://leetcode.com/problems/minesweeper/)
*/
public char[][] updateBoard(char[][] board, int[] click) {
    if(board[click[0]][click[1]] == 'M')
    {
        board[click[0]][click[1]] = 'X';
        return board;
    }
    revealhelper(click[0], click[1], board);
    return board;
}

public void revealhelper(int row, int col, char[][] board)
{
    int m = board.length, n = board[0].length;
    if(row<0 || col<0 || row>=m || col>=n || board[row][col]!='E')
        return;
    int dir[][] = {{1,0},{1,1},{0,1}, {0,-1}, {-1,-1}, {1,-1}, {-1, 1}, {-1,0}};
    int count_empty = get_count_empty(dir, board, m, n, row, col);
    if(count_empty ==0)
    {
        board[row][col] = 'B';
        for(int[] d: dir)
            revealhelper(row+d[0], col+d[1], board);
    }
    else
        board[row][col] = (char)(count_empty+'0');
}
public int get_count_empty(int dir[][], char[][] board, int m, int n, int row, int col)
{
    int new_row, new_col, total_count=0;
    for(int d[]: dir)
    {
        new_row = d[0]+row;
        new_col = d[1]+col;
        if(new_row>-1 && new_col>-1 && new_row<m && new_col<n && board[new_row][new_col]=='M')
            total_count+=1;
    }
    return total_count;
}

/*
    124. PROBLEM DESCRIPTION (https://leetcode.com/problems/valid-perfect-square/)
*/
public boolean isPerfectSquare(int num) {
    int lb=1, ub = num/2, mid;
    while(lb<ub)
    {
        mid = lb + (ub-lb)/2;
        if (1.0*num/mid > mid)
            lb = mid+1;
        else
            ub = mid;
    }
    return lb*lb == num;
}

/*
    125. PROBLEM DESCRIPTION (https://leetcode.com/problems/n-queens-ii/)
*/
public int totalNQueens(int n) {
    boolean col[] = new boolean[n], diag1[] = new boolean[2*n-1], diag2[] = new boolean[2*n-1];
    return solve(0, col, diag1, diag2, n);
}
public int solve(int row, boolean col[], boolean diag1[], boolean diag2[], int n)
{
    if(row==n)
        return 1;

    int total_count = 0;
    for(int iter_col=0; iter_col<n; iter_col++)
    {
        if(col[iter_col] || diag1[row+iter_col] || diag2[n-1+row-iter_col])
            continue;
        col[iter_col] = true;
        diag1[row+iter_col] = true;
        diag2[n-1+row-iter_col] = true;
        total_count += solve(row+1, col, diag1, diag2, n);
        col[iter_col] = false;
        diag1[iter_col+row] = false;
        diag2[n-1+row-iter_col] = false;
    }
    return total_count;
}

/*
    126. PROBLEM DESCRIPTION (https://leetcode.com/problems/remove-duplicates-from-sorted-list/)
*/
public ListNode deleteDuplicates(ListNode head) {
    ListNode cur_node = head, next_node;
    while(cur_node != null)
    {
        next_node = cur_node.next;
        while(next_node!=null && next_node.val==cur_node.val)
            next_node = next_node.next;
        cur_node.next = next_node;
        cur_node = cur_node.next;
    }
    return head;
}

/*
    127. PROBLEM DESCRIPTION (https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/)
*/
public ListNode deleteDuplicates(ListNode head) {
    ListNode dummyhead = new ListNode();
    ListNode result_iter = dummyhead;
    while(head!=null)
    {
        int cur_val = head.val;
        if(head.next!=null && head.next.val==cur_val)
        {
            while(head!=null && head.val==cur_val)
                head = head.next;
        }
        else
        {
            result_iter.next = head;
            result_iter = result_iter.next;
            head = head.next;
        }
    }
    result_iter.next = null;
    return dummyhead.next;
}

/*
    128. PROBLEM DESCRIPTION (https://leetcode.com/problems/partition-list/)
*/
public ListNode partition(ListNode head, int x) {
    ListNode greater_than_head = new ListNode(), less_than_head = new ListNode();
    ListNode iter_greater_than_head = greater_than_head, iter_less_than_head = less_than_head;
    while(head!=null)
    {
        if(head.val<x)
        {
            iter_less_than_head.next = head;
            iter_less_than_head = iter_less_than_head.next;
        }
        else
        {
            iter_greater_than_head.next = head;
            iter_greater_than_head = iter_greater_than_head.next;
        }
        head = head.next;
    }
    iter_less_than_head.next = greater_than_head.next;
    iter_greater_than_head.next = null;
    return less_than_head.next;
}

/*
    129. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximal-rectangle/)
*/
public int maximalRectangle(char[][] matrix) {
    int m = matrix.length, n = matrix[0].length, result = 0, popped_index, cur_length;
    int height[] = new int[n+1];
    Stack<Integer> stck;
    for(int i=0; i<m;i++)
    {
        stck = new Stack<>();
        for(int j=0;j<=n;j++)
        {
            int cur_value = (j<n?matrix[i][j]-'0':-1);
            if(cur_value==1)
                height[j]++;
            else if(j<n)
                height[j]=0;
            while(!stck.isEmpty() && height[j]<=height[stck.peek()])
            {
                popped_index = stck.pop();
                cur_length = j-1-(stck.isEmpty()?-1:stck.peek());
                result = Math.max(result, cur_length*height[popped_index]);
            }
            stck.push(j);
        }
    }
    return result;
}

/*
    130. PROBLEM DESCRIPTION (https://leetcode.com/problems/reverse-linked-list
*/
public ListNode reverseBetween(ListNode head, int left, int right) {
    ListNode dummyhead = new ListNode(), prev; 
    dummyhead.next = head;
    head = dummyhead;
    for(int i=1; i<left; i++)
        head = head.next;
    prev = head;
    head = head.next;
    for(int i=0; i<right-left; i++)
    {
        ListNode temp = head.next;
        head.next = temp.next;
        temp.next = prev.next;
        prev.next = temp;
    }
    return dummyhead.next;
}

/*
    131. PROBLEM DESCRIPTION (https://leetcode.com/problems/array-partition/)
*/
public int arrayPairSum(int[] nums) {
    Arrays.sort(nums);
    int total_sum = 0;
    for(int i=0; i<nums.length; i+=2)
        total_sum += nums[i];
    return total_sum;
}

/*
    132. PROBLEM DESCRIPTION (https://leetcode.com/problems/super-ugly-number/)
*/
public int nthSuperUglyNumber(int n, int[] primes) {
    record Tuple(long product, int prime, int index){};

    PriorityQueue<Tuple> pq = new PriorityQueue<>(Comparator.comparingLong(Tuple::product).thenComparingInt(Tuple::prime));
    int cur_idx = 1;
    int result[] = new int[n];
    result[0] = 1;
    for(int p: primes)
        pq.offer(new Tuple(1, p, 0));
    while(cur_idx<n)
    {
        Tuple popped_ele = pq.poll();
        if(popped_ele.product()!=result[cur_idx-1])
            result[cur_idx++] = (int)popped_ele.product();
        
        pq.offer(new Tuple((long)popped_ele.prime()*result[popped_ele.index()], popped_ele.prime(), popped_ele.index+1 ));
    }
    return result[n-1];
}

public int nthSuperUglyNumber(int n, int[] primes) {
    int result[]= new int[n], len= primes.length;
    result[0]=1;
    int count_idx[] = new int[len];
    for(int i=1; i<n;i++)
    {
        long min_num_now = (long)primes[0] * result[count_idx[0]];
        for(int j=1; j<len; j++)
            min_num_now = Math.min(min_num_now, (long)primes[j]*result[count_idx[j]]);
        for(int j=0; j<len; j++)
            if(min_num_now == (long)primes[j]*result[count_idx[j]])
                count_idx[j]++;
        result[i] = (int)min_num_now;
    }
    return result[n-1];
}

/*
    133. PROBLEM DESCRIPTION (https://leetcode.com/problems/image-smoother/)
*/
public int[][] imageSmoother(int[][] img) {
    int m = img.length, n = img[0].length, dir[][] = {{0,1},{0,-1},{1,0},{1,-1},{-1,0},{-1,-1},{1,1},{-1,1}};
    int result[][] = new int[m][n];
    for(int i=0; i<m; i++)
        for (int j=0;j<n;j++)
            result[i][j] = averaging_helper(img, i, j, dir, m, n);
    return result;
}
public int averaging_helper(int[][] img, int row, int col, int dir[][], int m, int n)
{
    int total_neighbor_count = 1, total_sum = img[row][col], new_row, new_col;
    for(int d[]: dir)
    {
        new_row = d[0]+row;
        new_col = d[1]+col;
        if(new_row>-1 && new_col>-1 && new_row<m && new_col<n)
        {
            total_sum += img[new_row][new_col];
            total_neighbor_count += 1;
        }
    }
    return total_sum/total_neighbor_count;
}

/*
    134. PROBLEM DESCRIPTION (https://leetcode.com/problems/binary-tree-tilt/)
*/
int total_tilt = 0;
public int findTilt(TreeNode root) {
    helper(root);
    return total_tilt;
}
public int helper(TreeNode root)
{
    if(root == null)
        return 0;
    int leftsum = helper(root.left), rightsum = helper(root.right);
    total_tilt += Math.abs(leftsum-rightsum);
    return leftsum+rightsum+root.val; 
}

/*
    135. PROBLEM DESCRIPTION (https://leetcode.com/problems/distribute-candies/)
*/
public int distributeCandies(int[] candyType) {
    HashSet<Integer> hset = new HashSet<>();
    for(int x: candyType)
        hset.add(x);
    return Math.min(hset.size(), candyType.length/2);
}

/*
    136. PROBLEM DESCRIPTION (https://leetcode.com/problems/trapping-rain-water/)
*/
public int trap(int[] height) {
    int left=0, right=height.length-1, result=0;
    int left_max_encountered = height[left] , right_max_encountered = height[right];
    while(left<right)
    {
        if(height[left]<=height[right])
        {
            left_max_encountered = Math.max(left_max_encountered, height[left]);
            result+=left_max_encountered-height[left];
            left++;
        }
        else
        {
            right_max_encountered = Math.max(right_max_encountered, height[right]);
            result+=right_max_encountered-height[right];
            right--;
        }
    }
    return result;
}

/*
    137. PROBLEM DESCRIPTION (https://leetcode.com/problems/first-unique-character-in-a-string/)
*/
public int firstUniqChar(String s) {
    int char_map[] = new int[26];
    char[] s_arr = s.toCharArray();
    for(char c: s_arr)
        char_map[c-'a']++;
    for(int i=0; i<s_arr.length; i++)
    {
        char c = s_arr[i];
        if(char_map[c-'a']==1)
            return i;
    }
    return -1;
}

/*
    138. PROBLEM DESCRIPTION (https://leetcode.com/problems/perfect-squares/)
*/
public int numSquares(int n) {
    int dp[] = new int[n+1], cur_square;
    for(int i=1;i<=n;i++)
    {
        dp[i] = i;
        for(int j=1; j*j<=i;j++)
        {
            cur_square = j*j;
            dp[i] = Math.min(dp[i], 1+dp[i-cur_square]);
        }
    }
    return dp[n];
}

/*
    139. PROBLEM DESCRIPTION (https://leetcode.com/problems/path-sum/)
*/
public boolean hasPathSum(TreeNode root, int targetSum) {
    if(root==null)
        return false;
    int cur_sum = targetSum-root.val;
    if(cur_sum==0 & root.left==null && root.right==null)
        return true;
    return hasPathSum(root.left, cur_sum) | hasPathSum(root.right, cur_sum);
}

/*
    140. PROBLEM DESCRIPTION (https://leetcode.com/problems/merge-k-sorted-lists/)
*/
public ListNode mergeKLists(ListNode[] lists) {
    if(lists.length==0)
        return null;
    return mergeHelper(lists, 0, lists.length-1);
}

public ListNode merge(ListNode left, ListNode right)
{
    ListNode dummy = new ListNode();
    ListNode head = dummy;
    while(left!=null && right!=null)
    {
        if(left.val<=right.val)
        {
            dummy.next = left;
            left = left.next;
        }
        else
        {
            dummy.next = right;
            right = right.next;
        }
        dummy = dummy.next;
    }
    dummy.next = (left==null?right:left);
    return head.next;
}

public ListNode mergeHelper(ListNode[] lists, int lb, int ub)
{
    if(lb==ub)
        return lists[lb];
    int mid = (lb+ub)/2;
    ListNode left = mergeHelper(lists, lb, mid), right = mergeHelper(lists, mid+1, ub);
    return merge(left, right);
}

/*
    141. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-increasing-path-in-a-matrix/)
*/
public int longestIncreasingPath(int[][] matrix) {
    int m=matrix.length, n=matrix[0].length, longest_path = 0, dir[][]={{1,0},{0,1},{-1,0},{0,-1}};
    int memo[][] = new int[m][n];
    for(int i=0;i<m;i++)
        Arrays.fill(memo[i],-1);
    for(int i=0; i<m; i++)
        for(int j=0; j<n; j++)
            longest_path = Math.max(longest_path, helper(matrix,i,j, dir,  m,  n, memo));
    return longest_path;
}

public int helper(int[][] matrix, int row, int col, int[][] dir, int m, int n, int[][] memo)
{
    if(memo[row][col]>-1)
        return memo[row][col];
    int cur_max_path = 0, cur_num = matrix[row][col];
    for(int d[]: dir)
    {
        int new_row = d[0]+row, new_col=d[1]+col;
        if(new_row>-1 && new_col>-1 && new_row<m && new_col<n && matrix[new_row][new_col]>cur_num)
            cur_max_path = Math.max(cur_max_path, helper(matrix, new_row, new_col, dir, m, n, memo));
    }
    memo[row][col] = cur_max_path+1;
    return memo[row][col];
}

/*
    142. PROBLEM DESCRIPTION (https://leetcode.com/problems/intersection-of-two-arrays-ii/)
*/
public int[] intersect(int[] nums1, int[] nums2) {
    HashMap<Integer, Integer> hmap = new HashMap<>();
    int answer[] = new int[nums1.length], index=0;
    for(int x: nums1)
        hmap.put(x, hmap.getOrDefault(x, 0)+1);
    for(int x: nums2)
    {
        if(hmap.getOrDefault(x, 0)>0)
        {
            hmap.put(x, hmap.get(x)-1);
            answer[index++] = x;
        }
    }
    return Arrays.copyOf(answer, index);
}

/*
    143. PROBLEM DESCRIPTION (https://leetcode.com/problems/reverse-string/)
*/
public void reverseString(char[] s) {
    int n=s.length;
    char temp;
    for(int i=0; i<n/2; i++)
    {
        temp = s[i];
        s[i] = s[n-1-i];
        s[n-1-i] = temp;
    }
}

/*
    144. PROBLEM DESCRIPTION (https://leetcode.com/problems/merge-intervals/)
*/
public int[][] merge(int[][] intervals) {
    Arrays.sort(intervals, (a,b)->(Integer.compare(a[0],b[0])));
    int current_start = intervals[0][0], current_end = intervals[0][1], answer[][] = new int[intervals.length][2], index = 0;
    for(int interval[]: intervals)
    {
        if(interval[0]>current_end)
        {
            answer[index++] = new int[]{current_start, current_end};
            current_start = interval[0];
            current_end = interval[1];
        }
        else
            current_end = Math.max(current_end, interval[1]);
    }
    answer[index++] = new int[]{current_start, current_end};
    return Arrays.copyOf(answer, index);
}

/*
    145. PROBLEM DESCRIPTION (https://leetcode.com/problems/median-of-two-sorted-arrays/)
*/
public double findMedianSortedArrays(int[] nums1, int[] nums2) {
    int n1=nums1.length, n2=nums2.length, L1, R1, L2, R2, mid1, mid2;
    if(n1>n2)
        return findMedianSortedArrays(nums2, nums1);
    int lb=0, ub = 2*n1, mid;
    while(lb<=ub)
    {
        mid1 = (lb+ub)/2;
        mid2 = n1+n2-mid1;
        L1 = mid1==0?Integer.MIN_VALUE:nums1[(mid1-1)/2];
        L2 = mid2==0?Integer.MIN_VALUE:nums2[(mid2-1)/2];
        R1 = mid1==2*n1?Integer.MAX_VALUE:nums1[mid1/2];
        R2 = mid2==2*n2?Integer.MAX_VALUE:nums2[mid2/2];
        if(R2<L1)
            ub = mid1-1;
        else if(R1<L2)
            lb = mid1+1;
        else
            return (double)(Math.min(R1,R2) + Math.max(L1,L2))/2.0;
    }
    return -1;
}

/*
    146. PROBLEM DESCRIPTION (https://leetcode.com/problems/excel-sheet-column-title/)
*/
public String convertToTitle(int columnNumber) {
    StringBuffer sb = new StringBuffer();
    while(columnNumber>0)
    {
        columnNumber--;
        sb.insert(0,(char)('A'+columnNumber%26));
        columnNumber/=26;
    }
    return sb.toString();
}

/*
    147. PROBLEM DESCRIPTION (https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)
*/
public int[] twoSum(int[] numbers, int target) {
    int left = 0, right=numbers.length-1, cur_sum;
    while(left<right)
    {
        cur_sum = numbers[left] + numbers[right];
        if(cur_sum <target)
            left++;
        else if(cur_sum > target)
            right--;
        else
            return new int[]{left+1, right+1};
    }
    return new int[]{-1,-1};
}

/*
    148. PROBLEM DESCRIPTION (https://leetcode.com/problems/zigzag-conversion/)
*/
public String convert(String s, int numRows) {
    if(numRows==1)
        return s;
    StringBuffer sb_arr[] = new StringBuffer[numRows], result= new StringBuffer();
    for(int i=0;i<numRows; i++)
        sb_arr[i] = new StringBuffer();
    int direction = 1, current_row=-1;
    for(char c: s.toCharArray())
    {
        current_row += direction;
        sb_arr[current_row].append(c);
        if(current_row==0)
            direction=1;
        else if (current_row==numRows-1)
            direction=-1;
    }
    for(StringBuffer sb: sb_arr)
        result.append(sb);
    return result.toString();
}

/*
    149. PROBLEM DESCRIPTION (https://leetcode.com/problems/sum-root-to-leaf-numbers/)
*/
public int sumNumbers(TreeNode root) {
    return helper(root, 0);
}
public int helper(TreeNode root, int cur_num)
{
    if(root==null)
        return 0;
    int cur_sum = cur_num*10 + root.val;
    if(root.left==null && root.right==null)
        return cur_sum;
    int left_sum = helper(root.left, cur_sum), right_sum = helper(root.right, cur_sum);
    return left_sum+right_sum;
}

/*
    150. PROBLEM DESCRIPTION (https://leetcode.com/problems/burst-balloons/)
*/
public int maxCoins(int[] nums) {
    int new_n = nums.length+2, n = nums.length, right, cur_prod;
    int extended_nums[]=new int[new_n], dp[][] = new int[new_n][new_n];
    for(int i=0; i<n;i++)
        extended_nums[i+1] = nums[i];
    extended_nums[0] = 1;
    extended_nums[new_n-1] = 1;
    for(int size=2; size<new_n; size++)
    {
        for(int left=0; left<new_n-size; left++)
        {
            right = left+size;
            for(int k=left+1; k<right; k++)
            {
                cur_prod = extended_nums[left]*extended_nums[k]*extended_nums[right];
                dp[left][right] = Math.max(dp[left][right], cur_prod+dp[left][k]+dp[k][right]);
            }
        }
    }
    return dp[0][new_n-1];
}

/*
    151. PROBLEM DESCRIPTION (https://leetcode.com/problems/isomorphic-strings/)
*/
public boolean isIsomorphic(String s, String t) {
    HashMap<Character, Character> hmap = new HashMap<>();
    HashSet<Character> reverse_set = new HashSet<>();
    char s_arr[]=s.toCharArray(), t_arr[]=t.toCharArray(), cur_s, cur_t;
    int n = s_arr.length;
    for(int i=0; i<n; i++)
    {
        cur_s = s_arr[i];
        cur_t = t_arr[i];
        if(hmap.containsKey(cur_s))
        {
            if(hmap.get(cur_s)!=cur_t)
                return false;
        }
        else
        {
            if(reverse_set.contains(cur_t))
                return false;
            hmap.put(cur_s, cur_t);
            reverse_set.add(cur_t);
        }
    }
    return true;
}

/*
    152. PROBLEM DESCRIPTION (https://leetcode.com/problems/ugly-number/)
*/
public boolean isUgly(int n) {
    if(n<=0)
        return false;
    while(n%2==0)
        n/=2;
    while(n%5==0)
        n/=5;
    while(n%3==0)
        n/=3;
    return n==1;
}

/*
    153. PROBLEM DESCRIPTION (https://leetcode.com/problems/restore-ip-addresses/)
*/
public List<String> restoreIpAddresses(String s) {
    List<String> result = new ArrayList<>();
    int n = s.length();
    helper(s.toCharArray(), result, 0, new ArrayList<String>(), n);
    return result;
}
public void helper(char[] sarr, List<String> result, int current_index, List<String> ip_list, int n)
{
    if(current_index == n)
        return;
    int ip_index=ip_list.size()-1;
    if(ip_index==2)
    {
        int subip_len = n - current_index;
        if((subip_len==1) || (subip_len<4 && sarr[current_index]!='0'))
        {
            StringBuffer sb = new StringBuffer();
            for(String x: ip_list)
            {
                sb.append(x);
                sb.append('.');
            }
            int cur_num = 0;
            for(int i=current_index; i<n; i++)
            {
                cur_num = cur_num*10 + (sarr[i]-'0');
                sb.append(sarr[i]);
            }
            if(cur_num>255)
                return;
            result.add(sb.toString());
        }
        return;
    }
    int cur_num=0;
    for(int i=0;i<3 && i+current_index<n;i++)
    {
        char c = sarr[i+current_index];
        cur_num = cur_num*10 + (c-'0');
        if(i==0 && sarr[current_index]=='0')
        {
            ip_list.add(String.valueOf(c));
            helper(sarr, result, current_index+i+1, ip_list, n);
            ip_list.remove(ip_list.size()-1);
            return;
        }
        if(cur_num>255)
            return;
        ip_list.add(String.valueOf(cur_num));
        helper(sarr, result, current_index+i+1, ip_list, n);
        ip_list.remove(ip_list.size()-1);
    }
}

/*
    154. PROBLEM DESCRIPTION (https://leetcode.com/problems/triangle/)
*/
public int minimumTotal(List<List<Integer>> triangle) {
    int triangle_size = triangle.size();
    List<Integer> dp_prev =triangle.get(triangle.size()-1), dp_cur;
    for(int size = 1; size<triangle_size; size++)
    {
        dp_cur = new ArrayList<>();
        for(int i=0; i<triangle_size-size; i++)
            dp_cur.add(triangle.get(triangle_size-size-1).get(i)+Math.min(dp_prev.get(i), dp_prev.get(i+1)));
        dp_prev = dp_cur;
    }
    return dp_prev.get(0);
}

/*
    155. PROBLEM DESCRIPTION (https://leetcode.com/problems/binary-tree-paths/)
*/
public List<String> binaryTreePaths(TreeNode root) {
    List<String> result = new ArrayList<>();
    helper(root, result, new StringBuffer());
    return result;
}
public void helper(TreeNode root, List<String> result, StringBuffer sb)
{
    if(root==null)
        return;
    String cur_str = String.valueOf(root.val);
    sb.append(cur_str);
    if(root.left==null && root.right==null)
    {
        result.add(sb.toString());
        sb.setLength(sb.length()-cur_str.length());
        return;
    }
    sb.append("->");
    helper(root.left, result, sb);
    helper(root.right, result, sb);
    sb.setLength(sb.length()-2-cur_str.length());
}

/*
    156. PROBLEM DESCRIPTION (https://leetcode.com/problems/count-of-smaller-numbers-after-self/)
*/
public List<Integer> countSmaller(int[] nums) {
    HashSet<Integer> hset = new HashSet<>();
    for(int x: nums)
        hset.add(x);
    int sorted_int[] = new int[hset.size()], index=0;
    for(int x:hset)
        sorted_int[index++] = x;
    Arrays.sort(sorted_int);
    HashMap<Integer, Integer> rank_map = new HashMap<>();
    for(int i=0;i<sorted_int.length;i++)
        rank_map.put(sorted_int[i], i+1);
    
    int BIT[] = new int[sorted_int.length+1], result[] = new int[nums.length],current_rank;

    for(int i=nums.length-1; i>=0; i--)
    {
        current_rank = rank_map.get(nums[i]);
        result[i] = query(BIT, current_rank-1);
        update(BIT, current_rank);
    }
    return Arrays.stream(result).boxed().toList();
}

public int query(int[] BIT, int i)
{
    int total = 0;
    while(i>0)
    {
        total += BIT[i];
        i -= i & -i;
    }
    return total;
}

public void update(int BIT[], int i)
{
    while(i<BIT.length)
    {
        BIT[i]++;
        i += i & -i;
    }
}

/*
    157. PROBLEM DESCRIPTION (https://leetcode.com/problems/intersection-of-two-arrays/)
*/
public int[] intersection(int[] nums1, int[] nums2) {
    HashSet<Integer> hset = new HashSet<>();
    int result[] = new int[nums1.length], index=0;
    for(int x: nums1)
        hset.add(x);
    for(int x: nums2)
    {
        if(hset.contains(x))
        {
            hset.remove(x);
            result[index++]=x;
        }
    }
    return Arrays.copyOf(result, index);
}

/*
    158. PROBLEM DESCRIPTION (https://leetcode.com/problems/the-skyline-problem/)
*/
public List<List<Integer>> getSkyline(int[][] buildings) {
    List<int[]> events = new ArrayList<>();
    for (int[] b : buildings) {
        events.add(new int[]{b[0], -b[2], b[1]}); // x_start, -height, dist_exist
        events.add(new int[]{b[1], 0, 0});
    }
    events.sort((a, b) -> {
        if (a[0] != b[0]) {
            return Integer.compare(a[0], b[0]);
        }
        return Integer.compare(a[1], b[1]);
    });
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
    pq.offer(new int[]{0, Integer.MAX_VALUE});
    List<List<Integer>> result = new ArrayList<>();
    int prevMax = 0;
    for (int[] event : events) {
        int x = event[0];
        if (event[1] < 0) {
            pq.offer(new int[]{-event[1], event[2]});
        }
        while (pq.size() > 1 && pq.peek()[1] <= x) {
            pq.poll();
        }
        int currMax = pq.peek()[0];
        if (currMax != prevMax) {
            result.add(Arrays.asList(x, currMax));
            prevMax = currMax;
        }
    }
    return result;
}

/*
    159. PROBLEM DESCRIPTION (http://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/)
*/
public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
    if(root==null)
        return null;
    if(root==p || root==q)
        return root;
    TreeNode left = lowestCommonAncestor(root.left, p, q), right = lowestCommonAncestor(root.right, p, q);
    if(left!=null && right!=null)
        return root;
    if(left==null)
        return right;
    return left;
}

/*
    160. PROBLEM DESCRIPTION (https://leetcode.com/problems/h-index/)
*/
public int hIndex(int[] citations) {
    Arrays.sort(citations);
    int n = citations.length, num_documents;
    for(int i=0; i<n; i++)
    {
        num_documents = n-i;
        if(num_documents<=citations[i])
            return num_documents;
    }
    return 0;
}

/*
    161. PROBLEM DESCRIPTION (https://leetcode.com/problems/sum-of-left-leaves/)
*/
public int sumOfLeftLeaves(TreeNode root) {
    return helper(root.left , true) + helper(root.right, false);
}
public int helper(TreeNode root, boolean isleft)
{
    if(root==null)
        return 0;
    int total = 0;
    if(root.left==null && root.right==null && isleft)
        total += root.val;
    return total + helper(root.left, true) + helper(root.right, false);
}

/*
    162. PROBLEM DESCRIPTION (https://leetcode.com/problems/ransom-note/)
*/
public boolean canConstruct(String ransomNote, String magazine) {
    HashMap<Character, Integer> hmap = new HashMap<>();
    for(char c: magazine.toCharArray())
        hmap.put(c, hmap.getOrDefault(c,0)+1);
    for(char c: ransomNote.toCharArray())
    {
        if(hmap.getOrDefault(c,0) == 0)
            return false;
        hmap.put(c, hmap.get(c)-1);
    }
    return true;
}

/*
    163. PROBLEM DESCRIPTION (https://leetcode.com/problems/reconstruct-itinerary/)
*/
public List<String> findItinerary(List<List<String>> tickets) {
    HashMap<String, PriorityQueue<String>> hmap = new HashMap<>();
    for(List<String> ticket: tickets)
    {
        String src = ticket.get(0), dest = ticket.get(1);
        if(!hmap.containsKey(src))
            hmap.put(src, new PriorityQueue<>((a,b)->a.compareTo(b)));
        hmap.get(src).offer(dest);
    }
    LinkedList<String> result = new LinkedList<>();
    helper("JFK", hmap, result);
    return result;
}

public void helper(String src, HashMap<String, PriorityQueue<String>> hmap, List<String> result)
{
    PriorityQueue<String> pq = hmap.getOrDefault(src, new PriorityQueue<>());
    while(pq.size()>0)
    {
        String popped_airport = pq.poll();
        helper(popped_airport, hmap, result);
    }
    result.addFirst(src);
}

/*
    164. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-number-of-refueling-stops/)
*/
public int minRefuelStops(int target, int startFuel, int[][] stations) {
    PriorityQueue<Integer> pq = new PriorityQueue<>();
    int num_refuels=0, current_x=0, currentFuel = startFuel;
    for(int[] station: stations)
    {
        currentFuel -= (station[0]-current_x);
        while(!pq.isEmpty() && currentFuel<0)
        {
            num_refuels++;
            currentFuel -= pq.poll();
        }
        if(currentFuel<0)
            return -1;
        pq.offer(-station[1]);
        current_x = station[0];
    }
    while(!pq.isEmpty() && currentFuel<(target-current_x))
    {
        num_refuels++;
        currentFuel -= pq.poll();
    }
    return (currentFuel>=target-current_x)?num_refuels:-1;
}

/*
    165. PROBLEM DESCRIPTION (https://leetcode.com/problems/largest-rectangle-in-histogram/)
*/
public int largestRectangleArea(int[] heights) {
    int result = 0, n=heights.length, cur_height, popped_height, x_len;
    Deque<Integer> stck = new ArrayDeque<>();
    for(int i=0; i<=n; i++)
    {
        cur_height = i==n?0:heights[i];
        while(!stck.isEmpty() && cur_height<=heights[stck.peek()])
        {
            popped_height = stck.pop();
            x_len = i - (stck.isEmpty()?0:stck.peek()+1);
            result = Math.max(result, x_len * heights[popped_height]);
        }
        stck.push(i);
    }
    return result;
}

/*
    166. PROBLEM DESCRIPTION (https://leetcode.com/problems/count-complete-tree-nodes/)
*/
public int countNodes(TreeNode root) {
    if(root==null)
        return 0;
    int leftheight = heighthelper(root.left), rightheight = heighthelper(root.right);
    if(leftheight==rightheight)
        return (1<<leftheight) + countNodes(root.right);
    return (1<<rightheight) + countNodes(root.left);
}
public int heighthelper(TreeNode root)
{
    if(root==null)
        return 0;
    return 1+heighthelper(root.left);
}

/*
    167. PROBLEM DESCRIPTION (https://leetcode.com/problems/sliding-window-maximum/)
*/
public int[] maxSlidingWindow(int[] nums, int k) {
    Deque<Integer> q = new ArrayDeque<>();
    int max_result = nums[0],n=nums.length, cur_num, previous_cutoff_index;
    int result[] = new int[n-k+1];
    for(int i=0;i<n;i++)
    {
        cur_num = nums[i];
        previous_cutoff_index = i-k;
        while(!q.isEmpty() && previous_cutoff_index>=q.peekFirst())
            q.pollFirst();
        while(!q.isEmpty() && cur_num>=nums[q.peekLast()])
            q.pollLast();
        q.addLast(i);
        if(i-k+1<0)
            continue;
        result[i-k+1] = nums[q.peekFirst()];
    }
    return result;
}

/*
    168. PROBLEM DESCRIPTION (https://leetcode.com/problems/summary-ranges/)
*/
public List<String> summaryRanges(int[] nums) {
    List<String> result = new ArrayList<>();
    int n = nums.length, idx=0, start_idx, end_idx;
    while(idx<n)
    {
        start_idx = idx;
        end_idx = idx+1;
        while(end_idx<n && nums[end_idx]==nums[end_idx-1]+1)
            end_idx+=1;
        if(start_idx == end_idx-1)
            result.add(String.valueOf(nums[start_idx]));
        else
            result.add(nums[start_idx]+"->"+nums[end_idx-1]);
        idx = end_idx;
    }
    return result;
}

/*
    169. PROBLEM DESCRIPTION (https://leetcode.com/problems/first-missing-positive/)
*/
public int firstMissingPositive(int[] nums) {
    int n = nums.length, idx=0;
    while(idx<n)
    {
        int cur_idx = nums[idx]-1;
        if(cur_idx>=0 && cur_idx<n && nums[idx]!=nums[cur_idx])
            swap(nums, cur_idx, idx);
        else
            idx+=1;
    }
    for(int i=0;i<n;i++)
        if(nums[i]!=i+1)
            return i+1;
    return n+1;
}
public void swap(int nums[], int x, int y)
{
    int temp = nums[x];
    nums[x] = nums[y];
    nums[y] = temp;
}

/*
    170. PROBLEM DESCRIPTION (https://leetcode.com/problems/binary-tree-maximum-path-sum/)
*/
int max_path;
public int maxPathSum(TreeNode root) {
    max_path = root.val;
    helper(root);
    return max_path;
}
public int helper(TreeNode root)
{
    if(root==null)
        return 0;
    int leftsum = Math.max(helper(root.left), 0), rightsum = Math.max(helper(root.right), 0);
    max_path = Math.max(max_path, leftsum+rightsum+root.val);
    return root.val+Math.max(leftsum, rightsum);
}

/*
    171. PROBLEM DESCRIPTION (https://leetcode.com/problems/decode-string/)
*/
public String decodeString(String s) {
    s = s+"]";
    int current_number=0, n=s.length(), idx=0;
    StringBuffer sb = new StringBuffer(), ans = new StringBuffer();
    Deque<String> stck = new ArrayDeque<>();
    stck.add("[");
    while(idx<n)
    {
        char cur_c = s.charAt(idx);
        if(cur_c==']')
        {
            sb = new StringBuffer();
            int repeat_count = 0, multiplication_power = 0;
            while(Character.isLetter(stck.peekLast().charAt(0)))
                sb.insert(0,stck.pollLast());
            StringBuffer repeat_sb = new StringBuffer(); 
            stck.pollLast();
            while(!stck.isEmpty() && (stck.peekLast().length()==1) && Character.isDigit(stck.peekLast().charAt(0)))
                repeat_count += (stck.pollLast().charAt(0)-'0')*(Math.pow(10,multiplication_power++));
            repeat_count = Math.max(1, repeat_count);
            repeat_sb.repeat(sb.toString(),repeat_count);
            stck.add(repeat_sb.toString());
        }
        else
            stck.add(String.valueOf(cur_c));
        idx+=1;
    }
    return stck.peek();
}

/*
    172. PROBLEM DESCRIPTION (https://leetcode.com/problems/missing-number/)
*/
public int missingNumber(int[] nums) {
    int sum = 0, n=nums.length;
    for(int x:nums)
        sum += x;
    return n*(n+1)/2 - sum;
}

/*
    173. PROBLEM DESCRIPTION (https://leetcode.com/problems/kth-smallest-element-in-a-bst/)
*/
public int kthSmallest(TreeNode root, int k) {
    Deque<TreeNode> stck = new ArrayDeque<>();
    while(stck!=null || root!=null)
    {
        while(root!=null)
        {
            stck.addLast(root);
            root = root.left;
        }
        TreeNode popped_node = stck.pollLast();
        if(--k == 0)
            return popped_node.val;
        root = popped_node.right;
    }
    return -1;
}

/*
    174. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-increasing-subsequence/)
*/
public int lengthOfLIS(int[] nums) {
    List<Integer> piles = new ArrayList<>();
    for(int x: nums)
    {
        int insert_index = binarysearch_helper(x, piles);
        if(insert_index == piles.size())
            piles.add(x);
        else
            piles.set(insert_index, x);
    }
    return piles.size();
}
public int binarysearch_helper(int n, List<Integer> piles)
{
    int lb = 0, ub = piles.size(), mid;
    while(lb<ub)
    {
        mid = (ub+lb)/2;
        if(piles.get(mid)<n)
            lb = mid+1;
        else
            ub = mid;
    }
    return lb;
}

/*
    175. PROBLEM DESCRIPTION (https://leetcode.com/problems/coin-change/)
*/
public int coinChange(int[] coins, int amount) {
    int dp[] = new int[amount+1];
    Arrays.fill(dp, amount+1);
    dp[0] = 0;
    for(int i=1;i<=amount;i++)
    {
        for(int j=0;j<coins.length;j++)
        {
            int prev_index = i-coins[j];
            if(prev_index<0)
                continue;
            dp[i]=Math.min(dp[prev_index]+1, dp[i]);
        }
    }
    return dp[amount]<=amount?dp[amount]:-1;
}

/*
    176. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-distance-between-bst-nodes/)
*/
public int minDiffInBST(TreeNode root) {
    Deque<TreeNode> stck = new ArrayDeque<>();
    int result = Integer.MAX_VALUE;
    TreeNode prev_node=null;
    while(!stck.isEmpty() || root!=null)
    {
        while(root!=null)
        {
            stck.add(root);
            root = root.left;
        }
        TreeNode popped_node = stck.pollLast();
        if(prev_node!=null)
            result = Math.min(result, popped_node.val-prev_node.val);
        prev_node = popped_node;
        root = popped_node.right;
    }
    return result;
}

/*
    177. PROBLEM DESCRIPTION (https://leetcode.com/problems/spiral-matrix/)
*/
public List<Integer> spiralOrder(int[][] matrix) {
    List<Integer> result = new ArrayList<>();
    int m=matrix.length, n=matrix[0].length, spiral_step = 0, row_idx=0, col_idx=0, direction[][] = {{0,1},{1,0},{0,-1}, {-1,0}}, dir_idx = 0;
    while(true)
    {
        int cur_dir[] = direction[dir_idx];
        dir_idx = (dir_idx+1)%4;
        if(cur_dir[0]!=0)
        {
            while(row_idx<m-spiral_step && row_idx>spiral_step)
            {
                result.add(matrix[row_idx][col_idx]);
                row_idx += cur_dir[0];
            }
            row_idx-=cur_dir[0];
            if(cur_dir[0]==1)
                col_idx--;
            else
            {
                spiral_step++; 
                col_idx++;
            }
        }
        else
        {
            while(col_idx<n-spiral_step && col_idx>=spiral_step)
            {
                result.add(matrix[row_idx][col_idx]);
                col_idx += cur_dir[1];
            }
            col_idx-=cur_dir[1];
            if(cur_dir[1]==1)
                row_idx++;
            else
                row_idx--;
        }
        if(result.size()==m*n)
            break;
    }
    return result;
}

/*
    178. PROBLEM DESCRIPTION (https://leetcode.com/problems/word-ladder/)
*/
public record Pair(String candidate, int sequence){};
public int ladderLength(String beginWord, String endWord, List<String> wordList) {
    HashSet<String> hset = new HashSet<>(wordList);
    Deque<Pair> q = new ArrayDeque<>();
    q.offerLast(new Pair(beginWord, 1));
    while(!q.isEmpty())
    {
        Pair popped_pair = q.pollFirst();
        String popped_str = popped_pair.candidate();
        int seq_len = popped_pair.sequence();
        if(popped_str.equals(endWord))
            return seq_len;
        add_to_q(popped_str, seq_len+1, hset, q); 
    }
    return 0;
}
public void add_to_q(String cur_str, int seq_len, HashSet<String> hset, Deque<Pair> q)
{
    int n = cur_str.length();
    char[] sarr = cur_str.toCharArray();
    for(int i=0;i<n;i++)
    {
        char orig = sarr[i];
        for(char c='a'; c<='z'; c++)
        {
            sarr[i] = c;
            String candidate_str = String.valueOf(sarr);
            if(hset.contains(candidate_str))
            {
                q.offerLast(new Pair(candidate_str, seq_len));
                hset.remove(candidate_str);
            }
        }
        sarr[i] = orig;
    }
}

/*
    179. PROBLEM DESCRIPTION (https://leetcode.com/problems/contains-duplicate-ii/)
*/
public boolean containsNearbyDuplicate(int[] nums, int k) {
    HashMap<Integer, Integer> hmap = new HashMap<>();
    int n=nums.length, cur_num;
    for(int i=0; i<n; i++)
    {
        cur_num = nums[i];
        int prev_index = hmap.getOrDefault(cur_num, i-k-1);
        if(i - prev_index <= k)
            return true;
        hmap.put(cur_num, i);
    }
    return false;
}

/*
    180. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-consecutive-sequence/)
*/
public int longestConsecutive(int[] nums) {
    Set<Integer> hset = new HashSet<>();
    for(int x: nums)
        hset.add(x);
    int result=0;
    for(int x: hset)
    {
        int cur_len = 0;
        if(!hset.contains(x-1))
        {
            while(hset.contains(x))
            {
                cur_len+=1;
                x+=1;
            }
            result = Math.max(cur_len, result);
        }
    }
    return result;
}

/*
    181. PROBLEM DESCRIPTION (https://leetcode.com/problems/regular-expression-matching/)
*/
public boolean isMatch(String s, String p) {
    int s_len= s.length(), p_len = p.length();
    char sArr[]=s.toCharArray(), pArr[]=p.toCharArray();
    Boolean memo[][] = new Boolean[s_len+1][p_len+1];
    memo[s_len][p_len] = true;
    return helper(sArr, pArr, memo, 0, 0, p_len, s_len);
}
public boolean helper(char sArr[], char pArr[], Boolean memo[][], int s_idx, int p_idx, int p_len, int s_len)
{
    if(s_idx==s_len && p_idx==p_len)
        return true;
    if(p_idx>=p_len || s_idx>s_len)
        return false;
    if(memo[s_idx][p_idx]!=null)
        return memo[s_idx][p_idx];
    boolean isMatched = false;
    if(s_idx<s_len)
        isMatched = (pArr[p_idx] =='.') || (pArr[p_idx]==sArr[s_idx]);
    if(p_idx+1<p_len && pArr[p_idx+1]=='*')
        memo[s_idx][p_idx] = helper(sArr, pArr, memo, s_idx, p_idx+2, p_len, s_len) || (isMatched && helper(sArr, pArr, memo, s_idx+1, p_idx, p_len, s_len) );
    else
        memo[s_idx][p_idx] = isMatched && helper(sArr, pArr, memo, s_idx+1, p_idx+1, p_len, s_len);
    return memo[s_idx][p_idx];
}

/*
    182. PROBLEM DESCRIPTION (https://leetcode.com/problems/unique-email-addresses/)
*/
public int numUniqueEmails(String[] emails) {
    Set<String> hset = new HashSet<String>();
    String localAddress, domainAddress;
    int indexOfAlpha, indexOfPlus;
    for(String email: emails)
    {
        indexOfAlpha = email.indexOf('@');
        localAddress = email.substring(0,indexOfAlpha);
        domainAddress = email.substring(indexOfAlpha, email.length());
        indexOfPlus = localAddress.indexOf('+');
        if(indexOfPlus>=0)
            localAddress = localAddress.substring(0,indexOfPlus);
        hset.add(localAddress.replace(".","")+domainAddress);
    }
    return hset.size();
}

/*
    183. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-window-substring/)
*/
public String minWindow(String s, String t) {
    int s_idx=0, s_len=s.length(), total_count_unmatched, start_idx = 0;
    int result = s_len+1, result_idx[]= new int[2];
    HashMap<Character, Integer> hmap = new HashMap<>(), count_hmap = new HashMap<>();
    char sArr[] = s.toCharArray(), tArr[] = t.toCharArray();
    for(char x: tArr)
        count_hmap.put(x, count_hmap.getOrDefault(x,0)+1);
    total_count_unmatched = count_hmap.size();
    start_idx = s_idx;
    while(s_idx<s_len)
    {
        char cur_s = s.charAt(s_idx);
        if(count_hmap.containsKey(cur_s))
        {
            int new_count = hmap.getOrDefault(cur_s,0)+1;
            hmap.put(cur_s, new_count);
            if(new_count==count_hmap.get(cur_s))
                total_count_unmatched--;
        }
        if(total_count_unmatched == 0)
        {
            start_idx = seek_start_idx(hmap, count_hmap, start_idx, sArr);
            if(result > s_idx-start_idx+1)
            {
                result = s_idx-start_idx+1;
                result_idx = new int[]{start_idx, s_idx};
            }
            start_idx = remove_element_idx(hmap, count_hmap, s_idx, start_idx, sArr);
            total_count_unmatched++;
        }
        s_idx++;
    }
    return (result==s_len+1)?"":s.substring(result_idx[0], result_idx[1]+1);
}

/*
    184. PROBLEM DESCRIPTION (https://leetcode.com/problems/power-of-three/)
*/
public boolean isPowerOfThree(int n) {
    if(n<1)
        return false;
    while(n%3==0)
        n /= 3;
    return n==1;
}

/*
    185. PROBLEM DESCRIPTION (https://leetcode.com/problems/top-k-frequent-elements/)
*/
public int[] topKFrequent(int[] nums, int k) {
    HashMap<Integer, Integer> hmap = new HashMap<>();
    for(int x: nums)
        hmap.put(x, hmap.getOrDefault(x, 0)+1);
    int freq_arr[][]= new int[hmap.size()][2], idx=0;
    for(Map.Entry<Integer, Integer> entr: hmap.entrySet())
        freq_arr[idx++] = new int[]{entr.getKey(), entr.getValue()};
    PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->Integer.compare(freq_arr[a][1], freq_arr[b][1]));
    for(int i=0; i<freq_arr.length;i++)
    {
        pq.offer(i);
        if(pq.size()>k)
            pq.poll();
    }
    int result[] = new int[k];
    for(int i=0;i<k;i++)
        result[i] = freq_arr[pq.poll()][0];
    return result;
}

public int remove_element_idx(HashMap<Character, Integer> hmap, HashMap<Character, Integer> count_hmap, int s_idx, int start_idx, char sArr[])
{
    char cur_s;
    int new_value;
    while(start_idx<=s_idx)
    {
        cur_s = sArr[start_idx++];
        if(hmap.containsKey(cur_s))
        {
            new_value = hmap.get(cur_s)-1;
            hmap.put(cur_s, new_value);
            if(new_value == count_hmap.get(cur_s)-1)
                break;
        }
    }
    return start_idx;
}

public int seek_start_idx(HashMap<Character, Integer> hmap, HashMap<Character, Integer> count_hmap, int start_idx, char sArr[])
{
    int new_value = 0;
    char cur_s;
    while(true)
    {
        cur_s = sArr[start_idx];
        if(hmap.containsKey(cur_s))
        {
            new_value = hmap.get(cur_s)-1;
            if(new_value==count_hmap.get(cur_s)-1)
                break;
            hmap.put(cur_s, new_value);
        }
        start_idx++;
    }
    return start_idx;
}

/*
    186. PROBLEM DESCRIPTION (https://leetcode.com/problems/next-permutation/)
*/
public void nextPermutation(int[] nums) {
    int n = nums.length;
    int index_left = n-2, index_right, temp;
    while(index_left>-1 && nums[index_left]>=nums[index_left+1])
        index_left--;
    if(index_left==-1)
    {
        reverse_helper(nums, 0, n-1);
        return;
    }
    index_right = index_left+1;
    while(index_right<n && nums[index_right]>nums[index_left])
        index_right++;
    index_right--;
    swap(nums, index_left, index_right);
    reverse_helper(nums, index_left+1, n-1);
}

public void swap(int nums[], int x, int y)
{
    int temp = nums[x];
    nums[x] = nums[y];
    nums[y] = temp;
}

public void reverse_helper(int nums[], int lb, int ub)
{
    while(lb<ub)
        swap(nums, lb++, ub--);
}

/*
    187. PROBLEM DESCRIPTION (https://leetcode.com/problems/search-in-rotated-sorted-array/)
*/
public int search(int[] nums, int target) {
    int n = nums.length, start_index, mid, end_index;
    start_index = get_starting_index(nums, 0, n-1);
    end_index = start_index+n-1;
    while(start_index<end_index)
    {
        mid = ((start_index+end_index)/2);
        if(nums[mid%n]<target)
            start_index = mid+1;
        else
            end_index = mid;
    }
    return nums[start_index%n]==target?start_index%n:-1;
}

public int get_starting_index(int nums[], int lb, int ub)
{
    int mid;
    while(lb<ub)
    {
        mid = (lb+ub)/2;
        if(nums[mid]<nums[ub])
            ub = mid;
        else
            lb = mid+1;
    }
    return lb;
}

/*
    188. PROBLEM DESCRIPTION (https://leetcode.com/problems/unique-paths-ii/)
*/
public int uniquePathsWithObstacles(int[][] obstacleGrid) {
    int m = obstacleGrid.length, n = obstacleGrid[0].length;
    int dp[] = new int[n];
    if(obstacleGrid[0][0]==1)
        return 0;
    dp[0] = 1;
    for(int row_idx=0; row_idx<m; row_idx++)
    {
        dp[0] = obstacleGrid[row_idx][0]==0?dp[0]:0;
        for(int col_idx=1; col_idx<n; col_idx++)
            dp[col_idx] = (obstacleGrid[row_idx][col_idx]==1?0:(dp[col_idx-1]+dp[col_idx]));
    }
    return dp[n-1];
}

/*
    189. PROBLEM DESCRIPTION (https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/)
*/
public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
    List<List<Integer>> result = new ArrayList<>();
    if(root==null)
        return result;
    Deque<TreeNode> cur_nodes = new ArrayDeque<>(), next_nodes;
    boolean left_to_right = true;
    cur_nodes.offer(root);
    while(!cur_nodes.isEmpty())
    {
        next_nodes = new ArrayDeque<>();
        List<Integer> result_line = new LinkedList<>();
        for(TreeNode x: cur_nodes)
        {
            result_line.add(x.val);
            if(x.left!=null)
                next_nodes.add(x.left);
            if(x.right!=null)
                next_nodes.add(x.right);
        }
        if(!left_to_right)
            Collections.reverse(result_line);
        result.add(result_line);
        cur_nodes = next_nodes;
        left_to_right = !left_to_right;
    }
    return result;
}

/*
    190. PROBLEM DESCRIPTION (https://leetcode.com/problems/island-perimeter/)
*/
public int islandPerimeter(int[][] grid) {
    int num_lines=0, m=grid.length, n=grid[0].length;
    for(int row_idx=0; row_idx<m; row_idx++)
    {
        for(int col_idx=0; col_idx<n; col_idx++)
        {
            if(grid[row_idx][col_idx]==1)
            {
                num_lines+=4;
                if(row_idx>0 && grid[row_idx-1][col_idx]==1)
                    num_lines-=2;
                if(col_idx>0 && grid[row_idx][col_idx-1]==1)
                    num_lines-=2;
            }
        }
    }
    return num_lines;
}

/*
    191. PROBLEM DESCRIPTION (https://leetcode.com/problems/word-break/)
*/
public boolean wordBreak(String s, List<String> wordDict) {
    boolean[] dp = new boolean[s.length()];
    for (int i = 0; i < s.length(); i++) {
        for (String word : wordDict) {
            if (i < word.length() - 1) {
                continue;
            }

            if (i == word.length() - 1 || dp[i - word.length()]) 
            {
                if (s.substring(i - word.length() + 1, i + 1).equals(word)) 
                {
                    dp[i] = true;
                    break;
                }
            }
        }
    }

    return dp[s.length() - 1];
}

/*
    192. PROBLEM DESCRIPTION (https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/)
*/
public int findMin(int[] nums) {
    int lb=0, ub=nums.length-1, mid;
    while(lb<ub)
    {
        mid = (lb+ub)/2;
        if(nums[mid]<nums[ub])
            ub = mid;
        else
            lb = mid+1;
    }
    return nums[lb];
}

/*
    193. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-size-subarray-sum/)
*/
public int minSubArrayLen(int target, int[] nums) {
    int start_idx = 0, sliding_sum = 0, n = nums.length;
    int result = n+1;
    for(int i=0; i<n; i++)
    {
        sliding_sum+=nums[i];
        while(sliding_sum>=target)
        {
            result = Math.min(result, i-start_idx+1);
            sliding_sum -= nums[start_idx++];
        }
    }
    return result==n+1?0:result;
}

/*
    194. PROBLEM DESCRIPTION (https://leetcode.com/problems/find-k-pairs-with-smallest-sums/)
*/
public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
    PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->(Integer.compare(a[0], b[0])));
    int len2 = nums2.length, len1 = nums1.length;
    List<List<Integer>> result = new ArrayList<>();
    for(int i=0; i<Math.min(len1, k); i++)
        pq.offer(new int[]{nums1[i]+nums2[0], i, 0});
    for(int i=0; i<k; i++)
    {
        int popped_ele[] = pq.poll();
        result.add(Arrays.asList(nums1[popped_ele[1]], nums2[popped_ele[2]]));
        if(popped_ele[2]+1<len2)
            pq.offer(new int[]{nums1[popped_ele[1]]+nums2[popped_ele[2]+1], popped_ele[1], popped_ele[2]+1});
    }
    return result;
}

/*
    195. PROBLEM DESCRIPTION (https://leetcode.com/problems/max-area-of-island/)
*/
public int maxAreaOfIsland(int[][] grid) {
    int m=grid.length, n=grid[0].length, result = 0, dir[][] = {{1,0}, {0,1}, {-1, 0}, {0,-1}};
    for(int i=0; i<m; i++)
    {
        for(int j=0; j<n; j++)
        {
            if(grid[i][j]==1)
                result = Math.max(result, helper(grid, i, j, m, n, dir));
        }
    }
    return result;
}
public int helper(int grid[][], int row, int col, int m, int n, int dir[][])
{
    int current_count = 0, new_row, new_col;
    grid[row][col] = 0;
    for(int d[]: dir)
    {
        new_row = row+d[0];
        new_col = col+d[1];
        if(new_row>-1 && new_col>-1 && new_row<m && new_col<n && grid[new_row][new_col]==1)
            current_count += helper(grid, new_row, new_col, m, n, dir);
    }
    return current_count+1;
}

/*
    196. PROBLEM DESCRIPTION (https://leetcode.com/problems/kth-largest-element-in-a-stream/)
*/
class KthLargest {
    private final PriorityQueue<Integer> pq; 
    private final int k;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.pq = new PriorityQueue<>();
        for(int x: nums)
            add(x);
    }
    
    public int add(int val) {
        this.pq.offer(val);
        if(this.pq.size()>k)
            this.pq.poll();
        return this.pq.peek();
    }
}

/*
    197. PROBLEM DESCRIPTION (https://leetcode.com/problems/k-th-symbol-in-grammar/)
*/
public int kthGrammar(int n, int k) {
    if (n==1)
        return 0;
    if(k%2==0)
        return 1-kthGrammar(n-1, k/2);
    return kthGrammar(n-1, (k+1)/2);
}

/*
    198. PROBLEM DESCRIPTION (https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/)
*/
public int shipWithinDays(int[] weights, int days) {
    int lb = weights[0], ub = 0, mid = 0, cur_weight, num_days_elapsed = 0;
    for(int w: weights)
    {
        lb = Math.max(w, lb);
        ub += w; 
    }

    while(lb<ub)
    {
        mid = (lb+ub)/2;
        cur_weight = mid;
        num_days_elapsed=0;
        for(int w: weights)
        {
            if(cur_weight<w)
            {
                cur_weight = mid;
                num_days_elapsed++;
            }
            cur_weight-=w;
        }
        if(num_days_elapsed+1>days)
            lb = mid+1;
        else
            ub = mid;
    }
    return lb;
}

/*
    199. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximum-level-sum-of-a-binary-tree/)
*/
public int maxLevelSum(TreeNode root) {
    Deque<TreeNode> dq= new ArrayDeque<>();
    int cur_level = 1, level_size, max_sum=root.val, max_level=1;
    dq.push(root);
    while(!dq.isEmpty())
    {
        level_size = dq.size();
        int cur_level_sum = 0;
        for(int i=0; i<level_size; i++)
        {
            TreeNode popped_node = dq.pollFirst();
            if(popped_node.left!=null)
                dq.addLast(popped_node.left);
            if(popped_node.right!=null)
                dq.addLast(popped_node.right);
            cur_level_sum += popped_node.val;
        }
        if(cur_level_sum>max_sum)
        {
            max_sum = cur_level_sum;
            max_level = cur_level;
        }
        cur_level+=1;
    }
    return max_level;
}

/*
    200. PROBLEM DESCRIPTION (https://leetcode.com/problems/shortest-unsorted-continuous-subarray/)
*/
public int findUnsortedSubarray(int[] nums) {
    int left = 1, right = nums.length-1, n =nums.length, min_num_misplaced, max_num_misplaced;
    while(left<=right && nums[left]>=nums[left-1])
        left++;
    if(left == right+1)
        return 0;
    right--;
    while(right>=0 && nums[right]<=nums[right+1])
        right--;
    min_num_misplaced = nums[left];
    for(int idx=left+1; idx<n;idx++)
        min_num_misplaced = Math.min(min_num_misplaced, nums[idx]);
    max_num_misplaced = nums[right];
    for(int idx=right-1; idx>-1; idx--)
        max_num_misplaced = Math.max(max_num_misplaced, nums[idx]);
    while(left>0 && nums[left-1]>min_num_misplaced)
        left--;
    while(right<n-1 && nums[right+1]<max_num_misplaced)
        right++;
    return right-left+1;
}

/*
    201. PROBLEM DESCRIPTION (https://leetcode.com/problems/check-if-array-pairs-are-divisible-by-k/)
*/
public boolean canArrange(int[] arr, int k) {
    int mod_bucket[]=new int[k];
    for(int x: arr)
    {
        int mod_val = ((x%k)+k)%k;
        mod_bucket[mod_val]++;
    }
    if(mod_bucket[0]%2!=0)
        return false;
    for(int idx=1; idx<(k+1)/2; idx++)
        if(mod_bucket[idx]!=mod_bucket[k-idx])
            return false;
    if(k%2==0 && mod_bucket[k/2]%2!=0)
        return false;
    return true;
}

/*
    202. PROBLEM DESCRIPTION (https://leetcode.com/problems/edit-distance/)
*/
public int minDistance(String word1, String word2) {
    int word1_len=word1.length(), word2_len = word2.length();
    int dp[][] = new int[word1_len+1][word2_len+1];
    for(int i=1;i<=word2_len;i++)
        dp[0][i] = i;
    for(int i=1;i<=word1_len;i++)
        dp[i][0] = i;
    for(int word1_idx=1; word1_idx<=word1_len; word1_idx++)
    {
        for(int word2_idx=1; word2_idx<=word2_len; word2_idx++)
        {
            int substitute_cost = dp[word1_idx-1][word2_idx-1] + (word1.charAt(word1_idx-1)==word2.charAt(word2_idx-1)?0:1);
            dp[word1_idx][word2_idx] = Math.min(substitute_cost, Math.min(dp[word1_idx-1][word2_idx], dp[word1_idx][word2_idx-1])+1);
        }
    }
    return dp[word1_len][word2_len];
}

/*
    203. PROBLEM DESCRIPTION (https://leetcode.com/problems/path-sum-ii/)
*/
public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
    List<List<Integer>> result = new ArrayList<>();
    helper(root, targetSum, new ArrayList<>(), result);
    return result;
}

public void helper(TreeNode root, int targetSum, List<Integer> cur_path, List<List<Integer>> result)
{
    if(root==null)
        return;
    targetSum -= root.val;
    cur_path.add(root.val);
    if(root.right==null && root.left==null && targetSum==0)
        result.add(new ArrayList<>(cur_path));
    helper(root.left, targetSum, cur_path, result);
    helper(root.right, targetSum, cur_path, result);
    cur_path.remove(cur_path.size()-1);
}

/*
    204. PROBLEM DESCRIPTION (https://leetcode.com/problems/partition-equal-subset-sum/)
*/
public boolean canPartition(int[] nums) {
    int n = nums.length, sum_nums=0;
    for(int x:nums)
        sum_nums += x;
    if(sum_nums%2 != 0)
        return false;
    sum_nums /= 2;
    boolean dp[] = new boolean[sum_nums+1];
    dp[0] = true;
    for(int x: nums)
        for(int iter_target=sum_nums; iter_target>=x; iter_target--)
            dp[iter_target] = dp[iter_target] | dp[iter_target-x];
    return dp[sum_nums];
}

/*
    205. PROBLEM DESCRIPTION (https://leetcode.com/problems/path-sum-iii/)
*/
public int pathSum(TreeNode root, int targetSum) {
    HashMap<Long, Integer> hmap = new HashMap<>();
    hmap.put(0l, 1);
    return helper(root, targetSum, hmap, 0);
}

public int helper(TreeNode root, int targetSum, HashMap<Long, Integer> hmap, long cur_sum_from_root)
{
    if(root==null)
        return 0;
    cur_sum_from_root += root.val;
    int cur_paths = hmap.getOrDefault(cur_sum_from_root-targetSum, 0);
    hmap.put(cur_sum_from_root, hmap.getOrDefault(cur_sum_from_root,0)+1);
    cur_paths += helper(root.left, targetSum, hmap, cur_sum_from_root) + helper(root.right, targetSum, hmap, cur_sum_from_root);
    hmap.put(cur_sum_from_root, hmap.get(cur_sum_from_root)-1);
    return cur_paths;
}

/*
    206. PROBLEM DESCRIPTION (https://leetcode.com/problems/palindromic-substrings/)
*/
public int countSubstrings(String s) {
    char sArr[] = s.toCharArray();
    int n = sArr.length, result = 0;
    for(int i=0; i<n-1;i++)
        result+= expand_from_center(sArr, i, i)+expand_from_center(sArr, i, i+1);
    return result + expand_from_center(sArr, n-1, n-1);
}
public int expand_from_center(char[] sArr, int left, int right)
{
    int result=0, n = sArr.length;
    while(left>=0 && right<n)
    {
        if(sArr[left--]!=sArr[right++])
            break;
        result++;
    }
    return result;
}

/*
    207. PROBLEM DESCRIPTION (https://leetcode.com/problems/remove-boxes/)
*/
public int removeBoxes(int[] boxes) {
    int dp[][][] = new int[100][100][100];
    return calculateScore(dp, boxes, 0, boxes.length-1, 0);
}
public int calculateScore(int dp[][][], int boxes[], int left, int right, int k)
{
    if(left>right)
        return 0;
    while(right>left && boxes[right]==boxes[right-1])
    {
        right--;
        k++;
    }
    if(dp[left][right][k]!=0)
        return dp[left][right][k];
    
    dp[left][right][k] = calculateScore(dp, boxes, left, right-1, 0) + (k+1)*(k+1);
    for(int i=left; i<right; i++)
    {
        if(boxes[i]==boxes[right])
            dp[left][right][k] = Math.max(dp[left][right][k], calculateScore(dp, boxes, left, i, k+1)+ calculateScore(dp, boxes, i+1, right-1, 0));
    }
    return dp[left][right][k];
}

/*
    208. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-palindrome/)
*/
public int longestPalindrome(String s) {
    HashMap<Character, Integer> hmap = new HashMap<>();
    boolean oddExists = false;
    int result = 0;
    for(char c: s.toCharArray())
        hmap.put(c, hmap.getOrDefault(c,0)+1);
    for(int value: hmap.values())
    {
        oddExists |= (value%2==1);
        result += (value/2)*2;
    }
    return result + (oddExists?1:0);
}

/*
    209. PROBLEM DESCRIPTION (https://leetcode.com/problems/reverse-vowels-of-a-string/)
*/
public String reverseVowels(String s) {
    String vowels = "aeiouAEIOU";
    char sArr[] = s.toCharArray();
    int left= 0, right = s.length()-1;
    while(left<right)
    {
        if(vowels.indexOf(sArr[left])==-1)
            left++;
        else if (vowels.indexOf(sArr[right])==-1)
            right--;
        else
        {
            char temp = sArr[left];
            sArr[left++] = sArr[right];
            sArr[right--] = temp;
        }
    }
    return String.valueOf(sArr);
}

/*
    210. PROBLEM DESCRIPTION (https://leetcode.com/problems/spiral-matrix-ii/)
*/
public int[][] generateMatrix(int n) {
    int spiral_depth = 0, matrix[][] = new int[n][n], cur_num = 1;
    while(cur_num<=n*n)
    {
        for(int col_idx=spiral_depth; col_idx<n-spiral_depth; col_idx++)
            matrix[spiral_depth][col_idx] = cur_num++;
        
        for(int row_idx=spiral_depth+1; row_idx<n-spiral_depth; row_idx++)
            matrix[row_idx][n-1-spiral_depth] = cur_num++;
        
        for(int col_idx=n-spiral_depth-2; col_idx>=spiral_depth; col_idx--)
            matrix[n-1-spiral_depth][col_idx] = cur_num++;
        
        for(int row_idx=n-spiral_depth-2; row_idx>spiral_depth; row_idx--)
            matrix[row_idx][spiral_depth] = cur_num++;
        spiral_depth++;
    }
    return matrix;
}

/*
    211. PROBLEM DESCRIPTION (https://leetcode.com/problems/unique-binary-search-trees/)
*/
public int numTrees(int n) {
    int dp[]= new int[n+1];
    dp[1] = 1;
    dp[0] = 1;
    for(int i=2; i<=n; i++)
        for(int j=0; j<i; j++)
            dp[i] += (dp[j]*dp[i-j-1]);
    return dp[n];
}

/*
    212. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-harmonious-subsequence/)
*/
public int findLHS(int[] nums) {
    HashMap<Integer, Integer> hmap = new HashMap<>();
    int result=0;
    for(int x: nums)
        hmap.put(x, hmap.getOrDefault(x, 0)+1);
    for(int k: hmap.keySet())
        if(hmap.containsKey(k-1))
            result = Math.max(result, hmap.get(k-1)+hmap.get(k));
    return result;
}

/*
    213. PROBLEM DESCRIPTION (https://leetcode.com/problems/subtree-of-another-tree/)
*/
public boolean isSubtree(TreeNode root, TreeNode subRoot) {
    if(root==null)
        return false;
    boolean isMatch = checkSubtree(root, subRoot);
    return isMatch || isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
}
public boolean checkSubtree(TreeNode root, TreeNode subRoot)
{
    if(root==null && subRoot==null)
        return true;
    if(root==null || subRoot==null)
        return false;
    if(root.val!=subRoot.val)
        return false;
    return checkSubtree(root.left, subRoot.left) && checkSubtree(root.right, subRoot.right);
}

/*
    214. PROBLEM DESCRIPTION (https://leetcode.com/problems/kth-smallest-number-in-multiplication-table/)
*/
public int findKthNumber(int m, int n, int k) {
    int left=1, right=m*n, mid;
    while(left<right)
    {
        mid = (left+right)/2;
        int count = 0;
        for(int m_val=1; m_val<=m; m_val++)
            count += Math.min(n, mid/m_val);
        if(count>=k)
            right = mid;
        else
            left = mid+1;
    }
    return left;
}

/*
    215. PROBLEM DESCRIPTION (https://leetcode.com/problems/frog-jump/)
*/
public boolean canCross(int[] stones) {
    int n =stones.length;
    boolean dp[][]= new boolean[n][n+1];
    dp[0][0] = true;
    for(int stone_idx=1; stone_idx<n; stone_idx++)
    {
        int cur_stone_pos = stones[stone_idx];
        for(int j=0; j<stone_idx; j++)
        {
            int jump_req = cur_stone_pos - stones[j];
            if(jump_req>n)
                continue;
            dp[stone_idx][jump_req] = dp[j][jump_req-1] || dp[j][jump_req];
            if(jump_req+1<=n)
                dp[stone_idx][jump_req] |= dp[j][jump_req+1];
        }
    }
    for(int i=0;i<=n;i++)
        if(dp[n-1][i])
            return true;
    return false;
}

/*
    216. PROBLEM DESCRIPTION (https://leetcode.com/problems/set-mismatch/)
*/
public int[] findErrorNums(int[] nums) {
    int n = nums.length, actual_sum=0, missing_number = 0;
    HashSet<Integer> hset = new HashSet<Integer>();
    for(int x: nums)
    {
        actual_sum += x;
        hset.add(x);
    }
    for(int i=1; i<=n;i++)
    {
        if(!hset.contains(i))
        {
            missing_number=i;
            break;
        }
    }
    int expected_sum = n*(n+1)/2;
    int added_number = actual_sum-expected_sum+missing_number;
    return new int[]{added_number, missing_number};
}

/*
    217. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximum-product-of-word-lengths/)
*/
public int maxProduct(String[] words) {
    int n = words.length, idx=0;
    int code_map[] = new int[n];
    for(String s:words)
    {
        int hashcode =0;
        for(char c:s.toCharArray())
            hashcode |= (1<<(c-'a'));
        code_map[idx++]=hashcode;
    }
    int result = 0;
    for(int i=0; i<n; i++)
    {
        int code1= code_map[i];
        for(int j=i+1; j<n; j++)
        {
            int code2 = code_map[j];
            if((code1 & code2) == 0)
                result = Math.max(result, words[i].length() * words[j].length());
        }
    }
    return result;
}

/*
    218. PROBLEM DESCRIPTION (https://leetcode.com/problems/shortest-distance-to-a-character/)
*/
public int[] shortestToChar(String s, char c) {
    int n=s.length();
    int result[]=new int[n], pos_idx_arr[] = new int[n], list_idx=0;
    Arrays.fill(result, n);
    char cArr[] = s.toCharArray();
    for(int i=0; i<n; i++)
        if(cArr[i]==c)
            pos_idx_arr[list_idx++] = i;
    int idx = 0; 
    for(int i=0; i<n; i++)
    {
        if(cArr[i]==c)
        {
            result[i]=0;
            idx++;
        }
        if(idx>0)
            result[i] = i - pos_idx_arr[idx-1];
        if(idx<list_idx)
            result[i] = Math.min(result[i], pos_idx_arr[idx] - i);
    }
    return result;
}

/*
    219. PROBLEM DESCRIPTION (https://leetcode.com/problems/integer-break/)
*/
public int integerBreak(int n) {
    int memo[] = new int[n+1];
    memo[1] = 1;
    helper(memo, n);
    return memo[n];
}
public int helper(int memo[], int n)
{
    if(memo[n]>0)
        return memo[n];
    int result = 0;
    for(int i=1; i<n; i++)
        result = Math.max(result, Math.max(n-i, helper(memo, n-i))*i);
    return memo[n] = result;
}

/*
    220. PROBLEM DESCRIPTION (https://leetcode.com/problems/degree-of-an-array/)
*/
public int findShortestSubArray(int[] nums) {
    int n=nums.length, result, degree = 1;
    HashMap<Integer, Integer> start_hmap = new HashMap<>(), end_hmap = new HashMap<>(), freq_hmap = new HashMap<>();
    for(int i=0; i<n; i++)
    {
        int cur_num = nums[i];
        if(!start_hmap.containsKey(cur_num))
        {
            start_hmap.put(cur_num, i);
            end_hmap.put(cur_num, i);
            freq_hmap.put(cur_num, 1);
        }
        else
        {
            end_hmap.put(cur_num, i);
            int prev_value = freq_hmap.get(cur_num);
            freq_hmap.put(cur_num, prev_value+1);
            degree = Math.max(degree, prev_value+1);
        }
    }
    result = n;
    for(int cur_num: freq_hmap.keySet())
        if(freq_hmap.get(cur_num)==degree)
            result = Math.min(result, end_hmap.get(cur_num)-start_hmap.get(cur_num)+1);
    return result;
}

/*
    221. PROBLEM DESCRIPTION (https://leetcode.com/problems/open-the-lock/)
*/
public int openLock(String[] deadends, String target) {
    HashSet<String> visited_hset = new HashSet<>(), deadends_hset = new HashSet<String>(Arrays.asList(deadends));
    Deque<String> bfs_q = new ArrayDeque<>();
    int num_turns = 0;
    bfs_q.addLast("0000");
    visited_hset.add("0000");
    while(!bfs_q.isEmpty())
    {
        int cur_level_size = bfs_q.size();
        for(int i=0; i<cur_level_size; i++)
        {
            String popped_node = bfs_q.pollFirst();
            if(deadends_hset.contains(popped_node))
                continue;
            if(popped_node.equals(target))
                return num_turns;
            char code_arr[] = popped_node.toCharArray();
            for(int j=0; j<4; j++)
            {
                char prev_char = code_arr[j];
                if(prev_char=='9')
                    code_arr[j]='0';
                else
                    code_arr[j]+=1;
                String reconstructed_arr = String.valueOf(code_arr);
                if(visited_hset.add(reconstructed_arr))
                    bfs_q.addLast(reconstructed_arr);
                if(prev_char=='0')
                    code_arr[j]='9';
                else
                    code_arr[j]= (char)(prev_char-1);
                reconstructed_arr = String.valueOf(code_arr);
                if(visited_hset.add(reconstructed_arr))
                    bfs_q.addLast(reconstructed_arr);
                code_arr[j] = prev_char;
            }
        }
        num_turns++;
    }
    return -1;
}

/*
    222. PROBLEM DESCRIPTION (https://www.geeksforgeeks.org/minimum-number-swaps-required-sort-array/)
*/
public static int num_swaps_required(int nums[])
{
    int n = nums.length, cycle_swaps=0;
    boolean visited[] = new boolean[n];
    HashMap<Integer, Integer> hmap = new HashMap<>();
    for(int i=0; i<n; i++)
        hmap.put(nums[i], i);
    Arrays.sort(nums);
    for(int i=0; i<n ; i++)
    {
        if(hmap.get(nums[i])==i || visited[i])
            continue;
        int j = i;
        while(!visited[j])
        {
            visited[j] = true;
            j=hmap.get(nums[j]);
            cycle_swaps+=1;
        }
        cycle_swaps-=1;
    }
    return cycle_swaps;
}

/*
    223. PROBLEM DESCRIPTION (https://leetcode.com/problems/number-of-provinces/)
*/
public int findCircleNum(int[][] isConnected) {
    int n = isConnected.length, num_provinces=0;
    boolean isVisited[] = new boolean[n];
    for(int i=0; i<n; i++)
    {
        if(isVisited[i])
            continue;
        isVisited[i]=true;
        num_provinces++;
        Deque<Integer> bfs_stck = new ArrayDeque<>();
        bfs_stck.offer(i);
        while(!bfs_stck.isEmpty())
        {
            int popped_node = bfs_stck.pollFirst();
            for(int j=i+1; j<n; j++)
            {
                if(!isVisited[j] && isConnected[popped_node][j]==1)
                {
                    bfs_stck.offerLast(j);
                    isVisited[j]=true;
                }
            }
        }
    }
    return num_provinces;
}

/*
    224. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-number-of-taps-to-open-to-water-a-garden/)
*/
public int minTaps(int n, int[] ranges) {
    int dp[] = new int[n+1];
    Arrays.fill(dp, n+1);
    dp[0]=0;
    for(int i=0; i<=n; i++)
    {
        int cur_tap_range = ranges[i];
        int start_idx = Math.max(0, i-cur_tap_range);
        for(int j= start_idx+1; j<=Math.min(n, i+cur_tap_range); j++)
            dp[j] = Math.min(dp[j], dp[start_idx]+1);
    }
    return dp[n]==n+1?-1:dp[n];
}

/*
    225. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-deletions-to-make-character-frequencies-unique/)
*/
public int minDeletions(String s) {
    int char_map[] = new int[26], n=s.length(), result = 0;
    char sArr[] = s.toCharArray();
    for(char c: sArr)
        char_map[c-'a']++;
    Arrays.sort(char_map);
    for(int i=24;i>=0;i--)
    {
        while(char_map[i] >= Math.max(char_map[i+1], 1))
        {
            result++;
            char_map[i]--;
        }
    }
    return result;
}

/*
    226. PROBLEM DESCRIPTION (https://leetcode.com/problems/find-n-unique-integers-sum-up-to-zero/)
*/
public int[] sumZero(int n) {
    int result[] = new int[n], cur_num=1;
    for(int i=0;i<n/2; i++)
    {
        result[2*i] = cur_num;
        result[2*i+1] -= cur_num;
        cur_num++;
    }
    return result;
}

/*
    227. PROBLEM DESCRIPTION (https://leetcode.com/problems/partition-array-into-disjoint-intervals/)
*/
public int partitionDisjoint(int[] nums) {
    int n=nums.length, cur_max = nums[0], overall_left_max = nums[0], result = 1;
    for(int i=1; i<n; i++)
    {
        if(nums[i]<overall_left_max)
        {
            overall_left_max = cur_max;
            result = i+1;
        }
        cur_max = Math.max(cur_max, nums[i]);
    }
    return result;
}

/*
    228. PROBLEM DESCRIPTION (https://leetcode.com/problems/video-stitching/)
*/
public int videoStitching(int[][] clips, int time) {
    Arrays.sort(clips, (a,b)->(Integer.compare(a[0], b[0])));
    int dp[] = new int[time+1], n=clips.length;
    Arrays.fill(dp, time+1);
    dp[0] = 0;
    for(int i=0;i<n; i++)
    {
        int start_idx = clips[i][0], end_idx = Math.min(time, clips[i][1]);
        for(int j=start_idx+1; j<=end_idx; j++)
            dp[j] = Math.min(dp[j], dp[start_idx]+1);
    }
    return (dp[time]==time+1?-1:dp[time]);
}

/*
    229. PROBLEM DESCRIPTION (https://leetcode.com/problems/koko-eating-bananas/)
*/
public int minEatingSpeed(int[] piles, int h) {
    int left = 0, right = 0, n = piles.length;
    for(int x: piles)
    {
        left += x;
        right = Math.max(right, x);
    }
    left /= h;
    left = Math.max(1, left);
    while(left<right)
    {
        int mid = (left+right)/2;
        if(calculate_days(piles, mid)>h)
            left = mid+1;
        else
            right = mid;
    }
    return left;
}
public int calculate_days(int piles[], int speed)
{
    int days = 0;
    for(int x:piles)
        days += (x+speed-1)/speed;
    return days;
}

/*
    230. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-common-subsequence/)
*/
public int longestCommonSubsequence(String text1, String text2) {
    char t1Arr[] = text1.toCharArray() , t2Arr[] = text2.toCharArray();
    int memo[][] = new int[t1Arr.length][t2Arr.length];
    for(int i=0;i<t1Arr.length; i++)
        Arrays.fill(memo[i], -1);
    int result = helper(t1Arr, t2Arr, 0, 0, memo);
    return result;
}
public int helper(char[] t1Arr, char[] t2Arr, int idx1, int idx2, int memo[][])
{
    if( (idx1==t1Arr.length) || (idx2==t2Arr.length) )
        return 0;
    if(memo[idx1][idx2]>=0)
        return memo[idx1][idx2];
    char cur_c1 = t1Arr[idx1], cur_c2 = t2Arr[idx2];
    int maximum_match = helper(t1Arr, t2Arr, idx1+1, idx2+1, memo);
    if(cur_c1 == cur_c2)
        maximum_match += 1;
    
    maximum_match = Math.max(maximum_match, helper(t1Arr, t2Arr, idx1+1, idx2, memo));
    maximum_match = Math.max(maximum_match, helper(t1Arr, t2Arr, idx1, idx2+1, memo));
    return memo[idx1][idx2] = maximum_match;
}

/*
    231. PROBLEM DESCRIPTION (https://leetcode.com/problems/unique-number-of-occurrences/)
*/
public boolean uniqueOccurrences(int[] arr) {
    HashMap<Integer, Integer> hmap = new HashMap<>();
    for(int x: arr)
        hmap.put(x, hmap.getOrDefault(x, 0)+1);
    HashSet<Integer> hset = new HashSet<>();
    for(int x: hmap.values())
        if(!hset.add(x))
            return false;
    return true;
}

/*
    232. PROBLEM DESCRIPTION (https://leetcode.com/problems/pancake-sorting/)
*/
public List<Integer> pancakeSort(int[] arr) {
    List<Integer> result = new ArrayList<>();
    int n = arr.length;
    int idx_map[] = new int[n];
    for(int i=0; i<n; i++)
        idx_map[arr[i]-1] = i+1;
    for(int i=0; i<n; i++)
    {
        int index_right = idx_map[i], cur_num = arr[i];
        if(index_right-1!=i)
        {
            addpancake(result, index_right);
            addpancake(result, index_right-i);
            addpancake(result, index_right-i-1);
            addpancake(result, index_right-i-2);
            addpancake(result, index_right-i-1);
            addpancake(result, index_right);
            idx_map[arr[i]-1] = index_right;
            arr[index_right-1] = arr[i];
        }
    }
    return result;
}
public void addpancake(List<Integer> result, int p)
{
    if(p<=1)
        return;
    if(!result.isEmpty() && p==result.get(result.size()-1))
        result.remove(result.size()-1);
    else
        result.add(p);
}

/*
    233. PROBLEM DESCRIPTION (https://leetcode.com/problems/cheapest-flights-within-k-stops/)
*/
public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
    int dist[] = new int[n];
    Arrays.fill(dist, -1);
    dist[src] = 0;
    for(int i=0; i<=k; i++)
    {
        int next_dist[] = Arrays.copyOf(dist, n);
        for(int f[]: flights)
            if(dist[f[0]]!=-1 && (next_dist[f[1]]==-1 || dist[f[0]]+f[2]<next_dist[f[1]]))
                next_dist[f[1]] = dist[f[0]]+f[2];
        dist = next_dist;
    }
    return dist[dst];
}

/*
    234. PROBLEM DESCRIPTION (https://leetcode.com/problems/check-if-all-1s-are-at-least-length-k-places-away/)
*/
public boolean kLengthApart(int[] nums, int k) {
    int prev = -1, n = nums.length;
    for(int i=0; i<n; i++)
    {
        if(nums[i]==1)
        {
            if(prev!=-1 && (i - prev-1)<k)
                return false;
            prev = i;
        }
    }
    return true;
}

/*
    235. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/)
*/
public int maxScore(int[] cardPoints, int k) {
    int n = cardPoints.length;
    int cur_sum = 0, result;
    for(int i=n-k; i<n; i++)
        cur_sum+=cardPoints[i];
    result = cur_sum;
    for(int i=n-k; i<n; i++)
    {
        cur_sum += cardPoints[i+k-n] - cardPoints[i];
        result = Math.max(result, cur_sum);
    }
    return result;
}

/*
    236. PROBLEM DESCRIPTION (https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/)
*/
public int numberOfSteps(int num) {
    int steps = 0;
    while(num>0)
    {
        if(num%2==0)
            num/=2;
        else
            num-=1;
        steps++;
    }
    return steps;
}

/*
    237. PROBLEM DESCRIPTION (https://leetcode.com/problems/making-a-large-island/)
*/
public int largestIsland(int[][] grid) {
    int n = grid.length, directions[][] = {{0,-1},{-1,0},{1,0},{0,1}}, current_island_number = 2, result = 0;
    HashMap<Integer, Integer> hmap = new HashMap<>();
    for(int i=0; i<n; i++) {
        for(int j=0; j<n; j++) {
            if(grid[i][j]==1) {
                int island_size = paint_islands(grid, i, j, current_island_number, directions, n);
                hmap.put(current_island_number++, island_size);
                result = Math.max(result, island_size);
            }
        }
    }

    for(int i=0; i<n; i++)
        for(int j=0; j<n; j++)
            if(grid[i][j]==0)
                result = Math.max(result, get_combined_island_size(grid, i, j, hmap, directions, n));
    return result;
}

public int paint_islands(int grid[][], int row, int col, int color_number, int directions[][], int n)
{
    grid[row][col] = color_number;
    int island_size = 1;
    for(int d[]: directions)
    {
        int new_row = d[0]+row;
        int new_col = d[1]+col;
        if(new_row>=0 && new_row<n && new_col<n && new_col>=0 && grid[new_row][new_col]==1)
            island_size += paint_islands(grid, new_row, new_col, color_number, directions, n);
    }
    return island_size;
}
public int get_combined_island_size(int grid[][], int row, int col, HashMap<Integer, Integer> hmap, int directions[][], int n)
{
    int current_size = 1;
    HashSet<Integer> hset = new HashSet<>();
    for(int d[]: directions)
    {
        int new_row = d[0]+row;
        int new_col = d[1]+col;
        if(new_row>=0 && new_col>=0 && new_row<n && new_col<n)
        {
            int cur_island_num = grid[new_row][new_col];
            if(cur_island_num!=0 && hset.add(cur_island_num))
                current_size += hmap.get(cur_island_num);
        }
    }
    return current_size;
}

/*
    238. PROBLEM DESCRIPTION (https://leetcode.com/problems/range-sum-of-bst/)
*/
public int rangeSumBST(TreeNode root, int low, int high) {
    if(root==null)
        return 0;
    int current_val = 0;
    if(root.val<high)
        current_val += rangeSumBST(root.right, low, high);
    if(root.val>low)
        current_val += rangeSumBST(root.left, low, high);
    if(root.val>=low && root.val<=high)
        current_val += root.val;
    return current_val;
}

/*
    239. PROBLEM DESCRIPTION (https://leetcode.com/problems/prison-cells-after-n-days/)
*/
public int[] prisonAfterNDays(int[] cells, int n) {
    HashMap<Integer, Integer> hmap = new HashMap<>();
    List<int[]> result_list = new ArrayList<>();
    result_list.add(cells);
    hmap.put(getHashCode(cells), 0);
    int idx = 1;
    while(idx<=n)
    {
        int next_cells[] = getNextCell(cells);
        int next_hashcode = getHashCode(next_cells);
        if(hmap.containsKey(next_hashcode))
        {
            int prev_idx = hmap.get(next_hashcode);
            int cycle_len = idx-prev_idx;
            int remainder = (n-prev_idx)%cycle_len;
            return result_list.get(prev_idx+remainder);
        }
        cells = next_cells;
        hmap.put(next_hashcode, idx);
        result_list.add(cells);
        idx++;
    }
    return cells;
}

public int getHashCode(int cells[])
{
    int bitcode = 0;
    for(int i=0; i<8; i++)
        bitcode = bitcode | (cells[i]<<i);
    return bitcode;
}

public int[] getNextCell(int cells[])
{
    int next_cells[] = Arrays.copyOf(cells, 8);
    next_cells[0] = next_cells[7] = 0;
    for(int i=1; i<7; i++)
        next_cells[i] = (cells[i-1]==cells[i+1]?1:0);
    return next_cells;
}

/*
    240. PROBLEM DESCRIPTION (https://leetcode.com/problems/baseball-game/)
*/
public int calPoints(String[] operations) {
    int scores[] = new int[operations.length], top = 0, result=0;
    for(String op: operations)
    {
        if(op.equals("+"))
        {
            scores[top] = scores[top-2]+scores[top-1];
            top++;
        }
        else if(op.equals("D"))
        {
            scores[top] = 2 * scores[top-1];
            top++;
        }
        else if(op.equals("C"))
            top--;
        else
        {
            int reconstructed_number = 0, start_idx = 0;
            if(op.charAt(0)=='-')
                start_idx++;
            for(int i=start_idx; i<op.length(); i++)
                reconstructed_number = 10*reconstructed_number + (op.charAt(i)-'0');
            if(start_idx==1)
                reconstructed_number = 0 - reconstructed_number;
            scores[top++] = reconstructed_number;
        }
    }
    for(int i=0; i<top; i++)
        result += scores[i];
    return result;
}

/*
    241. PROBLEM DESCRIPTION (https://leetcode.com/problems/reorganize-string/)
*/
public String reorganizeString(String s) {
    int char_count[] = new int[26], majority_index = 0, n = s.length(), result_idx=0;
    char sArr[] = s.toCharArray(), resultArr[] = new char[n];
    for(char c: sArr)
        char_count[c-'a']++;
    for(int i=1; i<26; i++)
        if(char_count[i]>char_count[majority_index])
            majority_index = i;
    if(char_count[majority_index] > (n+1)/2)
        return "";
    for(int i=0; i<char_count[majority_index]; i++)
    {
        resultArr[result_idx] = (char)(majority_index+'a');
        result_idx+=2;
    }
    for(int i=0; i<26; i++)
    {
        if(i==majority_index)
            continue;
        for(int count_iter=0; count_iter<char_count[i]; count_iter++)
        {
            if(result_idx>=n)
                result_idx = 1;
            resultArr[result_idx] = (char)(i+'a');
            result_idx += 2;
        }
    }
    return String.valueOf(resultArr);
}

/*
    242. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/)
*/
public int minAddToMakeValid(String s) {
    int result = 0, count_open=0;
    for(char c: s.toCharArray())
    {
        if(c=='(')
            count_open++;
        else
            count_open--;
        if(count_open<0)
        {
            result -= count_open;
            count_open = 0;
        }
    }
    return result + count_open;
}

/*
    243. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-repeating-character-replacement/)
*/
public int characterReplacement(String s, int k) {
    int result = 0, n = s.length(), start_idx = 0, max_freq = 0;
    HashMap<Character, Integer> hmap = new HashMap<>();
    for(int end_idx=0; end_idx<n; end_idx++)
    {
        char cur_c = s.charAt(end_idx);
        int cur_freq = hmap.getOrDefault(cur_c, 0)+1;
        hmap.put(cur_c, cur_freq);
        max_freq = Math.max(max_freq, cur_freq);
        if(end_idx - start_idx +1 - max_freq > k)
        {
            char start_c = s.charAt(start_idx);
            hmap.put(start_c, hmap.get(start_c)-1);
            start_idx++;
        }
        else
            result = Math.max(result, end_idx-start_idx+1);
    }
    return result;
}

/*
    244. PROBLEM DESCRIPTION (https://leetcode.com/problems/set-matrix-zeroes/)
*/
public void setZeroes(int[][] matrix) {
    int m=matrix.length, n =matrix[0].length;
    boolean first_row_zero = false;
    for(int x:matrix[0])
    {
        if(x==0)
        {
            first_row_zero = true;
            break;
        }
    }
    for(int j=0; j<n; j++)
    {
        for(int i=0; i<m; i++)
        {
            if(matrix[i][j]==0)
            {
                matrix[0][j] = 0;
                break;
            }
        }
    }
    for(int i=1; i<m; i++)
    {
        for(int j=0; j<n; j++)
        {
            if(matrix[i][j]==0)
            {
                matrix[i][0] = 0;
                break; 
            }
        }
    }
    for(int i=1; i<m;i++)
    {
        if(matrix[i][0]==0)
            Arrays.fill(matrix[i], 0);
    }
    for(int j=0; j<n; j++)
    {
        if(matrix[0][j]==0)
        {
            for(int i=1;i<m; i++)
                matrix[i][j] = 0;
        }
    }
    if(first_row_zero)
        Arrays.fill(matrix[0], 0);
    
}

/*
    245. PROBLEM DESCRIPTION (https://leetcode.com/problems/non-overlapping-intervals/)
*/
public int eraseOverlapIntervals(int[][] intervals) {
    Arrays.sort(intervals, (a,b)->(Integer.compare(a[1],b[1])));
    int n=intervals.length, cur_end = intervals[0][1], result =0;
    for(int i=1; i<n; i++)
    {
        if(intervals[i][0]<cur_end)
            result++;
        else
            cur_end = intervals[i][1];
    }
    return result;
}

/*
    246. PROBLEM DESCRIPTION (https://leetcode.com/problems/rotate-image/)
*/
public void rotate(int[][] matrix) {
    int n = matrix.length;
    for(int cur_step=0; cur_step<n/2; cur_step++)
    {
        for(int i=cur_step; i<n-cur_step-1; i++)
        {
            int prev_value = matrix[cur_step][i];
            matrix[cur_step][i] = matrix[n-1-i][cur_step];
            matrix[n-1-i][cur_step] = matrix[n-1-cur_step][n-1-i];
            matrix[n-1-cur_step][n-1-i] = matrix[i][n-1-cur_step];
            matrix[i][n-1-cur_step] = prev_value;
        }
    }
}

/*
    247. PROBLEM DESCRIPTION (https://leetcode.com/problems/pacific-atlantic-water-flow/)
*/
public List<List<Integer>> pacificAtlantic(int[][] heights) {
    int m=heights.length, n=heights[0].length, directions[][] = {{0,-1}, {-1,0}, {0, 1}, {1, 0}};
    Boolean pacific_reachable[][] = new Boolean[m][n], atlantic_reachable[][] = new Boolean[m][n];
    for(int row_idx=0; row_idx<m; row_idx++)
        island_explorer(heights, row_idx, 0, pacific_reachable, directions, m, n);
    for(int col_idx=0; col_idx<n; col_idx++)
        island_explorer(heights, 0, col_idx, pacific_reachable, directions, m, n);
    for(int row_idx=0; row_idx<m; row_idx++)
        island_explorer(heights, row_idx, n-1, atlantic_reachable, directions, m, n);
    for(int col_idx=0; col_idx<n; col_idx++)
        island_explorer(heights, m-1, col_idx, atlantic_reachable, directions, m, n);

    List<List<Integer>> result = new ArrayList<>();
    for(int row_idx=0; row_idx<m; row_idx++)
        for(int col_idx=0; col_idx<n; col_idx++)
            if(pacific_reachable[row_idx][col_idx]!=null && atlantic_reachable[row_idx][col_idx]!=null && (atlantic_reachable[row_idx][col_idx]==pacific_reachable[row_idx][col_idx]==true))
                result.add(Arrays.asList(row_idx, col_idx));
    return result;
}
public void island_explorer(int heights[][], int row, int col, Boolean ocean_reachable[][], int directions[][], int m, int n)
{
    ocean_reachable[row][col] = true;
    for(int d[]: directions)
    {
        int new_row = row+d[0], new_col = col+d[1];
        if(new_row>-1 && new_row<m && new_col>-1 && new_col<n && heights[new_row][new_col]>=heights[row][col] && ocean_reachable[new_row][new_col]==null)
            island_explorer(heights, new_row, new_col, ocean_reachable, directions, m, n);
    }
}

/*
    248. PROBLEM DESCRIPTION (https://leetcode.com/problems/insert-interval/)
*/
public int[][] insert(int[][] intervals, int[] newInterval) {
    int left=0, right=intervals.length-1, mid, n=intervals.length;
    if(n==0)
    {
        int result[][] = new int[1][2];
        result[0] = newInterval;
        return result;
    }
    while(left<right)
    {
        mid = (left+right)/2;
        if(intervals[mid][1] >= newInterval[0])
            right = mid;
        else
            left = mid+1;
    }
    if(newInterval[1]<intervals[left][0])
    {
        int result[][] = new int[n+1][2];
        result[left] = newInterval;
        for(int i=0;i<left;i++)
            result[i] = intervals[i];
        for(int i=left; i<n; i++)
            result[i+1] = intervals[i];
        return result;
    }
    if(newInterval[1]<=intervals[left][1])
    {
        intervals[left][0] = Math.min(intervals[left][0], newInterval[0]);
        return intervals;
    }
    if(newInterval[0]>intervals[left][1])
    {
        int result[][] = new int[n+1][2];
        for(int i=0; i<n; i++)
            result[i] = intervals[i];
        result[n] = newInterval;
        return result;
    }
    
    int start_idx = left, end_interval = newInterval[1], end_idx=n-1;
    right = end_idx;
    while(left<right)
    {
        mid = (left+right)/2;
        if(intervals[mid][1]<newInterval[1])
            left = mid+1;
        else
            right = mid;
    }
    if(intervals[left][0]>newInterval[1])
        left--;
    int new_interval_len = n - (left - start_idx);
    int result[][] = new int[new_interval_len][2];
    for(int i=0;i<start_idx;i++)
        result[i] = intervals[i];
    result[start_idx] = new int[]{Math.min(intervals[start_idx][0], newInterval[0]), Math.max(newInterval[1], intervals[left][1]) };
    for(int i = left+1; i<n; i++)
        result[start_idx+i-left] = intervals[i];
    return result;
}

/*
    249. PROBLEM DESCRIPTION (https://leetcode.com/problems/squares-of-a-sorted-array/)
*/
public int[] sortedSquares(int[] nums) {
    int positive_idx=0, negative_idx=0, n = nums.length;
    int result[] = new int[n], result_idx =0; 
    while(positive_idx<n && nums[positive_idx]<0)
        positive_idx++;
    negative_idx = positive_idx-1;
    while(positive_idx<n && negative_idx>-1)
    {
        if((0-nums[negative_idx])>nums[positive_idx])
            result[result_idx++] = nums[positive_idx]*nums[positive_idx++];
        else
            result[result_idx++] = nums[negative_idx]*nums[negative_idx--];
    }
    while(positive_idx<n)
        result[result_idx++] = nums[positive_idx]*nums[positive_idx++];
    while(negative_idx>-1)
        result[result_idx++] = nums[negative_idx]*nums[negative_idx--];
    return result;
}

/*
    250. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-word-in-dictionary/)
*/
public class TrieNode
{
    TrieNode charMap[] = new TrieNode[26];
    boolean isWord = false; 
    public TrieNode(){}
    public void addNode(String word)
    {
        TrieNode cur_node = this;
        for(int i=0; i<word.length(); i++)
        {
            char c = word.charAt(i);
            if(cur_node.charMap[c-'a']==null)
                cur_node.charMap[c-'a'] = new TrieNode();
            cur_node = cur_node.charMap[c-'a'];
        }
        cur_node.isWord=true;
    }
}
String result;
public String longestWord(String[] words) {
    TrieNode root = new TrieNode();
    result = new String();
    for(String w: words)
        root.addNode(w);
    findLongestWord(root, new StringBuffer());
    return result.toString();
}

public void findLongestWord(TrieNode root, StringBuffer sb)
{
    if(result.length()<sb.length())
        result = sb.toString();
    for(int i=0; i<26; i++)
    {
        if(root.charMap[i]!=null && root.charMap[i].isWord)
        {
            sb.append((char)(i+'a'));
            findLongestWord(root.charMap[i], sb);
            sb.setLength(sb.length()-1);
        }
    }
}

/*
    251. PROBLEM DESCRIPTION (https://leetcode.com/problems/all-possible-full-binary-trees/)
*/
public List<TreeNode> allPossibleFBT(int n) {
    HashMap<Integer, List<TreeNode>> cache = new HashMap<>();
    if(n%2==0)
        return new ArrayList<>();
    cache.put(1, List.of(new TreeNode()));
    return helper(n, cache);
}
public List<TreeNode> helper(int n, HashMap<Integer, List<TreeNode>> cache)
{
    if(cache.containsKey(n))
        return cache.get(n);
    List<TreeNode> cur_list = new ArrayList<>();
    cache.put(n, cur_list);
    for(int left_nodes=1; left_nodes<n-1; left_nodes+=2)
    {
        int right_nodes = n-1-left_nodes;
        List<TreeNode> left = helper(left_nodes, cache);
        List<TreeNode> right = helper(right_nodes, cache);
        for(TreeNode l: left)
        {
            for(TreeNode r:right)
            {
                TreeNode cur_root = new TreeNode(0, l, r);
                cur_list.add(cur_root);
            }
        }
    }
    return cur_list;
}

/*
    252. PROBLEM DESCRIPTION (https://leetcode.com/problems/tiling-a-rectangle-with-the-fewest-squares/)
*/
int result;
public int tilingRectangle(int n, int m) {
    result = -1;
    int height_remaining[] = new int[m];
    Arrays.fill(height_remaining, n);
    helper(height_remaining, m, 0);
    return result;
}
public void helper(int height_remaining[], int m, int cur_blocks_placed)
{
    int cur_max_height = height_remaining[0];
    for(int x: height_remaining)
        cur_max_height = Math.max(cur_max_height, x);
    if(result!=-1 && cur_blocks_placed==result)
        return;
    if(cur_max_height == 0)
    {
        if(result==-1 || result>cur_blocks_placed)
            result = cur_blocks_placed;
        return;
    }
    int cur_start = 0, cur_end, width = 0;
    while(height_remaining[cur_start]!=cur_max_height)
        cur_start++;
    cur_end = cur_start;
    while(cur_end+1<m && height_remaining[cur_end+1]==cur_max_height)
        cur_end++;
    width = cur_end-cur_start+1;
    int max_square_size = Math.min(width, cur_max_height);
    for(int square_side=max_square_size; square_side>0; square_side--)
    {
        Arrays.fill(height_remaining, cur_start, cur_start+square_side, cur_max_height-square_side);
        int new_max_height = cur_max_height-square_side;
        if(cur_start+square_side<m)
            new_max_height = height_remaining[cur_start+square_side];
        helper(height_remaining, m, cur_blocks_placed+1);
        Arrays.fill(height_remaining, cur_start, cur_start+square_side, cur_max_height);
    }
}

/*
    253. PROBLEM DESCRIPTION (https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/)
*/
public int numSubseq(int[] nums, int target) {
    Arrays.sort(nums);
    int n=nums.length, left_idx=0, modval = 1_000_000_007, result = 0;
    int right_idx = n-1, power[] = new int[n];
    power[0] = 1;
    for(int i=1; i<n; i++)
        power[i] = (power[i-1]*2)%modval;
    while(left_idx<=right_idx)
    {
        while(right_idx>=left_idx && nums[left_idx]+nums[right_idx]>target)
            right_idx--;
        int count_ele = right_idx-left_idx+1;
        if(count_ele>0)
            result = (result + power[count_ele-1]) % modval;
        left_idx++;
    }
    return result;
}

/*
    254. PROBLEM DESCRIPTION (https://leetcode.com/problems/repeated-dna-sequences/)
*/
public class TrieNode
{
    TrieNode char_map[] = new TrieNode[26];
    boolean isWord=false, isAdded = false;
    public boolean addWord(String w)
    {
        TrieNode cur_node = this;
        for(char c: w.toCharArray())
        {
            if(cur_node.char_map[c-'A'] == null)
                cur_node.char_map[c-'A'] = new TrieNode();
            cur_node = cur_node.char_map[c-'A'];
        }
        boolean toAdd = false;
        if(cur_node.isWord)
        {
            if(!cur_node.isAdded)
                toAdd = true;
            cur_node.isAdded = true;
        }
        cur_node.isWord = true;
        return toAdd;
    }
}

public List<String> findRepeatedDnaSequences(String s) {
    List<String> result = new ArrayList<>();
    int n=s.length();
    TrieNode root = new TrieNode();
    for(int i=0;i<=n-10; i++)
    {
        String cur_str = s.substring(i, i+10);
        if(root.addWord(cur_str))
            result.add(cur_str);
    }
    return result;
}

/*
    255. PROBLEM DESCRIPTION (https://leetcode.com/problems/k-closest-points-to-origin/)
*/
public int[][] kClosest(int[][] points, int k) {
    PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->(Integer.compare(a[0], b[0])));
    int result[][] = new int[k][2];
    for(int p[]: points)
        pq.offer(new int[]{p[0]*p[0]+ p[1]*p[1], p[0], p[1]});
    for(int i=0; i<k; i++)
    {
        int polled_item[] = pq.poll();
        result[i][0] = polled_item[1];
        result[i][1] = polled_item[2];
    }
    return result;
}

/*
    256. PROBLEM DESCRIPTION (https://leetcode.com/problems/sort-array-by-parity/)
*/
public int[] sortArrayByParity(int[] nums) {
    int left_idx = 0, right_idx = nums.length-1;
    while(left_idx<right_idx)
    {
        if(nums[left_idx]%2==0)
            left_idx++;
        else if(nums[right_idx]%2!=0)
            right_idx--;
        else
        {
            nums[left_idx] += nums[right_idx];
            nums[right_idx] = nums[left_idx]-nums[right_idx];
            nums[left_idx++] -= nums[right_idx--];
        }
    }
    return nums;
}

/*
    257. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximum-score-from-performing-multiplication-operations/)
*/
public int maximumScore(int[] nums, int[] multipliers) {
    int m = multipliers.length, n = nums.length;
    int dp[][] = new int[m+1][n+1];
    dp[0][0] = 0;
    for(int num_elements=1; num_elements<=m; num_elements++)
    {
        int cur_mult = multipliers[num_elements-1];
        for(int num_elements_front=0; num_elements_front<=num_elements; num_elements_front++)
        {
            int num_elements_rear = num_elements-num_elements_front;
            int cur_val = Integer.MIN_VALUE;
            if(num_elements_front>0)
                cur_val = dp[num_elements-1][num_elements_front-1] + nums[num_elements_front-1] * cur_mult;
            if(num_elements_rear>0 && num_elements>num_elements_front)
            {
                int right_val = dp[num_elements-1][num_elements_front] + nums[n-num_elements_rear]*cur_mult;
                if(cur_val<right_val) 
                    cur_val = right_val;
            }
            dp[num_elements][num_elements_front] = cur_val;
        }
    }
    int result = dp[m][0];
    for(int i=1; i<=m; i++)
        result = Math.max(result, dp[m][i]);
    return result;
}

/*
    258. PROBLEM DESCRIPTION (https://leetcode.com/problems/largest-perimeter-triangle/)
*/
public int largestPerimeter(int[] nums) {
    Arrays.sort(nums);
    for(int i=nums.length-3; i>=0; i--)
    {
        if (nums[i+2]<nums[i+1]+nums[i])
            return nums[i]+nums[i+1]+nums[i+2];
    }
    return 0;
}

/*
    259. PROBLEM DESCRIPTION (https://leetcode.com/problems/duplicate-zeros/)
*/
public void duplicateZeros(int[] arr) {
    int n=arr.length, idx=0;
    int cur_count=0;
    while(cur_count<n)
    {
        if(arr[idx]==0)
            cur_count++;
        cur_count++;
        idx++;
    }
    cur_count--;
    idx--;
    for(int i=idx; i>=0; i--)
    {
        if(arr[i]==0)
        {
            if(cur_count==n)
                cur_count--;
            else
                arr[cur_count--] = arr[i];
        }
        arr[cur_count--] = arr[i];
    }
}

/*
    260. PROBLEM DESCRIPTION (https://leetcode.com/problems/relative-sort-array/)
*/
public int[] relativeSortArray(int[] arr1, int[] arr2) {
    HashMap<Integer, Integer> arr1_count_map = new HashMap<>(); 
    HashSet<Integer> arr2_hset = new HashSet<>();
    for(int i=0;i<arr1.length; i++)
    {
        int cur_num = arr1[i];
        arr1_count_map.put(cur_num, arr1_count_map.getOrDefault(cur_num, 0)+1);
    }
    for(int x: arr2)
        arr2_hset.add(x);
    int result[] = new int[arr1.length], result_idx = 0;
    for(int x: arr2)
        for(int i=0; i<arr1_count_map.getOrDefault(x,0); i++)
            result[result_idx++] = x;
    
    int unsorted_start_idx = result_idx;
    for(int x:arr1)
        if(!arr2_hset.contains(x))
            result[result_idx++] = x;
    
    Arrays.sort(result, unsorted_start_idx, result_idx);
    return result;
}

/*
    261. PROBLEM DESCRIPTION (https://leetcode.com/discuss/interview-question/1469039/Amazon-OA-CountMaximumTeams/1086834)
*/
public int CountMaximumTeams(int[] skills, int maxSkillDifference, int teamSize)
{
    Arrays.sort(skills);
    int idx = 0, n= skills.length, result=0;
    while(idx+teamSize<=n)
    {
        if(skills[idx+teamSize-1] - skills[idx]<=maxSkillDifference)
        {
            result++;
            idx+=teamSize;
        }
        else
            idx++;
    }
    return result;
}

/*
    262. PROBLEM DESCRIPTION (https://leetcode.com/discuss/interview-question/1501685/AMAZON-or-OA-or-Find-Valid-Discount-Coupons)
*/
public boolean findValidCoupons(String coupon)
{
    Deque<Character> dq = new ArrayDeque<>();
    for(char c: coupon.toCharArray())
    {
        if(!dq.isEmpty() && c==dq.peekLast())
            dq.pollLast();
        else
            dq.offerLast(c);
    }
    return dq.size()==0;
}

/*
    263. PROBLEM DESCRIPTION (https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/)
*/
public int countComponents(int n, int[][] edges) {
    int parent[] = new int[n];
    for(int i=0;i<n; i++)
        parent[i] = i;
    for(int e[]: edges)
    {
        int x=e[0], y=e[1];
        if(parent[x] != parent[y])
            unionNodes(parent, x, y);
    }
    int result = 0;
    for(int i=0;i<n; i++)
        if(parent[i]==i)
            result++;
    return result;
}
public int getParent(int parent[], int x)
{
    int parent_x = parent[x];
    if(parent_x!=x)
        parent_x = getParent(parent, parent_x);
    return parent[x]=parent_x;
}
public void unionNodes(int parent[], int x, int y)
{
    int parent_x = getParent(parent, x), parent_y=getParent(parent, y);
    if(parent_x!=parent_y)
        parent[parent_x] = parent_y;
}

/*
    265. PROBLEM DESCRIPTION (https://leetcode.com/problems/count-nice-pairs-in-an-array/)
*/
public int countNicePairs(int[] nums) {
    int result =0, modval = 1_000_000_007;
    HashMap<Integer, Integer> hmap = new HashMap<>();
    for(int n:nums)
    {
        int x=n, rev_x = 0;
        while(x>0)
        {
            rev_x = 10*rev_x + x%10;
            x/=10;
        }
        int cur_diff = n-rev_x;
        result = (result+hmap.getOrDefault(cur_diff,0)) % modval;
        hmap.put(cur_diff, hmap.getOrDefault(cur_diff, 0)+1);
    }
    return result;
}

/*
    266. PROBLEM DESCRIPTION (https://leetcode.com/problems/rotating-the-box/)
*/
public char[][] rotateTheBox(char[][] boxGrid) {
    int m=boxGrid.length, n=boxGrid[0].length;
    char result[][] = new char[n][m];
    for(int i=0;i<n;i++)
        Arrays.fill(result[i], '.');
    for(int orig_row_idx=0; orig_row_idx<m; orig_row_idx++)
    {
        int result_row = n;
        for(int orig_col_idx=n-1; orig_col_idx>=0; orig_col_idx--)
        {
            char cur_cell = boxGrid[orig_row_idx][orig_col_idx];
            if(cur_cell=='*')
            {
                result_row = orig_col_idx;
                result[result_row][m-1-orig_row_idx]=cur_cell;
            }
            else if(cur_cell=='#')
            {
                result[--result_row][m-1-orig_row_idx]=cur_cell;
            }
        }
    }
    return result;
}

/*
    266_2. PROBLEM DESCRIPTION (https://leetcode.com/problems/squirrel-simulation/description/)
*/
public int minDistance(int height, int width, int[] tree, int[] squirrel, int[][] nuts) {
    int total_dist = 0, minimization_parameter = get_distance_bw_points(squirrel, nuts[0])-get_distance_bw_points(tree, nuts[0]);
    for(int nut[]: nuts)
    {
        int cur_tree_dist = get_distance_bw_points(nut, tree), cur_squirrel_dist = get_distance_bw_points(nut, squirrel);
        if(cur_squirrel_dist-cur_tree_dist < minimization_parameter)
            minimization_parameter = cur_squirrel_dist - cur_tree_dist;
        total_dist += 2*cur_tree_dist;
    }
    return total_dist + minimization_parameter;
}
public int get_distance_bw_points(int x[], int y[])
{
    return Math.abs(x[0]-y[0]) + Math.abs(x[1]-y[1]);
}

/*
    267. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximal-network-rank/)
*/
public int maximalNetworkRank(int n, int[][] roads) {
    HashSet<Integer>[] hset_list = new HashSet[n];
    for(int i=0; i<n; i++)
        hset_list[i] = new HashSet<>();
    for(int road[]: roads)
    {
        hset_list[road[0]].add(road[1]);
        hset_list[road[1]].add(road[0]);
    }
    int result = 0;
    for(int i=0; i<n; i++)
    {
        for(int j=i+1; j<n; j++)
        {
            int cur_rank = hset_list[i].size() + hset_list[j].size() - (hset_list[i].contains(j)?1:0);
            result = Math.max(result, cur_rank);
        }
    }
    return result;
}

/*
    268. PROBLEM DESCRIPTION (https://leetcode.com/problems/unique-paths-iii/)
*/
public int uniquePathsIII(int[][] grid) {
    int start_row=0, start_col=0, num_cells_remaining=0, m=grid.length, n=grid[0].length, dest_row=0, dest_col=0, directions[][] = {{1,0},{0,1},{-1,0},{0,-1}};
    boolean isVisited[][] = new boolean[m][n];
    for(int i=0;i<m;i++)
    {
        for(int j=0;j<n;j++)
        {
            int cur_cell = grid[i][j];
            if(cur_cell==-1)
                continue;
            if(cur_cell == 1)
            {
                start_row = i;
                start_col = j;
            }
            else if(cur_cell == 2)
            {
                dest_row = i;
                dest_col = j;
            }
            num_cells_remaining++;
        }
    }
    return bfs(dest_row, dest_col, num_cells_remaining, directions, m, n, start_row, start_col, grid, isVisited);
}
public int bfs(int row, int col, int num_cells_remaining, int directions[][], int m, int n, int start_row, int start_col, int grid[][], boolean isVisited[][])
{
    if(num_cells_remaining==1)
        return 1;
    if(start_row==row && start_col==col)
        return 0;
    isVisited[row][col] = true;
    int cur_paths = 0;
    for(int d[]: directions)
    {
        int new_row = d[0]+row, new_col = d[1]+col;
        if(new_row>-1 && new_row<m && new_col>-1 && new_col<n && !isVisited[new_row][new_col] && grid[new_row][new_col]!=-1)
            cur_paths += bfs(new_row, new_col, num_cells_remaining-1, directions, m, n, start_row, start_col, grid, isVisited);
    }
    isVisited[row][col] = false;
    return cur_paths;
}

/*
    269. PROBLEM DESCRIPTION (https://leetcode.com/problems/clone-graph/)
*/
public Node cloneGraph(Node node) {
    HashMap<Integer, Node> hmap = new HashMap<>();
    return bfs_createNode(node, hmap);
}
public Node bfs_createNode(Node orig_node, HashMap<Integer, Node> hmap)
{
    if(orig_node == null)
        return null;
    if(hmap.containsKey(orig_node.val))
        return hmap.get(orig_node.val);
    Node duplicate_node = new Node(orig_node.val);
    hmap.put(orig_node.val, duplicate_node);
    for(Node x: orig_node.neighbors)
        duplicate_node.neighbors.add(bfs_createNode(x, hmap));
    return duplicate_node;
}

/*
    270. PROBLEM DESCRIPTION (https://leetcode.com/problems/integer-to-english-words/)
*/
String under_ten[] = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"};
String under_twenty[] = {"Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
String under_hundred[] = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"}; 
public String numberToWords(int num) {
    if(num==0)
        return "Zero";
    return count_helper(num).toString();
}
public StringBuffer count_helper(int num)
{
    StringBuffer result = new StringBuffer();
    if(num<10)
        result = new StringBuffer(under_ten[num]);
    else if(num<20)
        result = new StringBuffer(under_twenty[num%10]);
    else if(num<100)
        result = new StringBuffer(under_hundred[num/10]).append((num%10==0?"":" "+count_helper(num%10)));
    else if(num<1_000)
        result = new StringBuffer(under_ten[num/100]).append(" Hundred").append((num%100==0?"":" "+count_helper(num%100)));
    else if(num<1_000_000)
        result = count_helper(num/1_000).append(" Thousand").append((num%1000==0?"":" "+count_helper(num%1_000)));
    else if(num<1_000_000_000)
        result = count_helper(num/1_000_000).append(" Million").append((num%1_000_000==0?"":" "+count_helper(num%1_000_000)));
    else
        result = count_helper(num/1_000_000_000).append(" Billion").append((num%1_000_000_000==0?"":" "+count_helper(num%1_000_000_000)));
    return result;
}

/*
    271. PROBLEM DESCRIPTION (https://leetcode.com/problems/meeting-rooms-ii/)
*/
public int minMeetingRooms(int[][] intervals) {
    Arrays.sort(intervals, (a,b)->(Integer.compare(a[0], b[0])));
    int max_result = 0;
    PriorityQueue<Integer> pq = new PriorityQueue<>();
    for(int interval[]: intervals)
    {
        while(!pq.isEmpty() && interval[0]>=pq.peek())
            pq.poll();
        pq.offer(interval[1]);
        max_result = Math.max(max_result, pq.size());
    }
    return max_result;
}

/*
    272. PROBLEM DESCRIPTION (https://leetcode.com/problems/the-maze-ii/)
*/
public int shortestDistance(int[][] maze, int[] start, int[] destination) {
    PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->(Integer.compare(a[2], b[2])));
    int m = maze.length, n = maze[0].length, directions[][] = {{0,1},{1,0},{-1,0},{0,-1}};
    int distance_visited_matrix[][] = new int[m][n];
    for(int i=0;i<m;i++)
        for(int j=0;j<n;j++)
            distance_visited_matrix[i][j] = m*n;
    if(maze[start[0]][start[1]]==1)
        return -1;
    pq.offer(new int[]{start[0], start[1], 0});
    while(!pq.isEmpty())
    {
        int popped_ele[] = pq.poll();
        if(popped_ele[2] > distance_visited_matrix[popped_ele[0]][popped_ele[1]])
            continue;
        if(popped_ele[0]==destination[0] && popped_ele[1]==destination[1])
            return popped_ele[2];
        distance_visited_matrix[popped_ele[0]][popped_ele[1]] = popped_ele[2];
        for(int d[]:directions)
        {
            int nr=popped_ele[0], nc=popped_ele[1], dist=0;
            while(nr+d[0]>=0 && nc+d[1]>=0 && nr+d[0]<m && nc+d[1]<n && maze[nr+d[0]][nc+d[1]]==0)
            {
                nr += d[0];
                nc += d[1];
                dist++;
            }
            if(dist+popped_ele[2]<distance_visited_matrix[nr][nc])
                pq.offer(new int[]{nr, nc, dist+popped_ele[2]});
        }
    }
    return -1;
}

/*
    273. PROBLEM DESCRIPTION (https://leetcode.com/problems/swap-nodes-in-pairs/)
*/
public ListNode swapPairs(ListNode head) {
    if(head==null || head.next==null)
        return head;
    ListNode dummy_head = new ListNode(), temp, return_node = head.next;
    dummy_head.next = head;
    while(dummy_head!=null && dummy_head.next!=null && dummy_head.next.next!=null)
    {
        temp = dummy_head.next.next;
        dummy_head.next.next = temp.next;
        temp.next = dummy_head.next;
        dummy_head.next = temp;
        dummy_head = temp.next;
    }
    return return_node;
}

/*
    273_2. PROBLEM DESCRIPTION (https://leetcode.com/problems/4sum/)
*/
public List<List<Integer>> fourSum(int[] nums, int target) {
    List<List<Integer>> result = new ArrayList<>();
    Arrays.sort(nums);
    int idx3, idx4, n = nums.length;
    long lowest_sum, highest_sum;
    for(int idx1=0; idx1<n-3; idx1++)
    {
        if(idx1>0 && nums[idx1-1]==nums[idx1])
            continue;
        lowest_sum = (long)nums[idx1]+nums[idx1+1]+nums[idx1+2]+nums[idx1+3];
        highest_sum = (long)nums[idx1]+nums[n-1]+nums[n-2]+nums[n-3];
        if(lowest_sum > target)
            break;
        if(highest_sum < target)
            continue;
        for(int idx2=idx1+1; idx2<n-2; idx2++)
        {
            if(idx2-1>idx1 && nums[idx2]==nums[idx2-1])
                continue;
            lowest_sum = (long)nums[idx1]+nums[idx2]+nums[idx2+1]+nums[idx2+2];
            highest_sum = (long)nums[idx1]+nums[idx2]+nums[n-1]+nums[n-2];
            if(lowest_sum > target)
                break;
            if(highest_sum < target)
                continue;
            idx3 = idx2+1;
            idx4 = n-1;
            while(idx3 < idx4)
            {
                long total_sum = (long)nums[idx1]+nums[idx2]+nums[idx3]+nums[idx4];
                if(total_sum<target)
                    idx3+=1;
                else if (total_sum>target)
                    idx4-=1;
                else
                {
                    List<Integer> cur_result = Arrays.asList(new Integer[]{nums[idx1], nums[idx2], nums[idx3], nums[idx4]});
                    result.add(cur_result);
                    idx3+=1;
                    idx4-=1;
                    while(idx3<idx4 && nums[idx3]==nums[idx3-1])
                        idx3++;
                    while(idx4>idx3 && nums[idx4]==nums[idx4+1])
                        idx4--;
                }
            }
        }
    }
    return result;
}

/*
    274. PROBLEM DESCRIPTION (https://leetcode.com/problems/reverse-nodes-in-k-group/)
*/
public ListNode reverseKGroup(ListNode head, int k) {
    ListNode prev = null, next=head, new_last_node = head;
    for(int i=0;i<k; i++)
    {
        if(next == null)
            return head;
        next = next.next;
    }
    for(int i=0; i<k; i++)
    {
        next = head.next;
        head.next = prev;
        prev = head;
        head = next;
    }
    new_last_node.next = reverseKGroup(next, k);
    return prev;
}

/*
    275. PROBLEM DESCRIPTION (https://leetcode.com/problems/jump-game-ii/)
*/
public int jump(int[] nums) {
    int maxReach = 0, n=nums.length, current_end = 0, num_jumps=0;
    for(int i=0; i<n-1; i++)
    {
        maxReach = Math.max(maxReach, i+nums[i]);
        if(current_end==i)
        {
            current_end = maxReach;
            num_jumps++;
        }
    }
    return num_jumps;
}

/*
    276. PROBLEM DESCRIPTION (https://leetcode.com/problems/rotate-list/)
*/
public ListNode rotateRight(ListNode head, int k) {
    if(k==0 || head==null)
        return head;
    ListNode fast_ptr=head, slow_ptr=head;
    int size_list = 0;
    while(fast_ptr!=null)
    {
        size_list++;
        fast_ptr = fast_ptr.next;
    }
    k %= size_list;
    if(k==0)
        return head;
    fast_ptr = head;
    for(int i=0; i<k; i++)
        fast_ptr = fast_ptr.next;
    while(fast_ptr.next!=null)
    {
        fast_ptr = fast_ptr.next;
        slow_ptr = slow_ptr.next;
    }
    fast_ptr.next = head;
    fast_ptr = slow_ptr.next;
    slow_ptr.next=null;
    return fast_ptr;
}

/*
    277. PROBLEM DESCRIPTION (https://leetcode.com/problems/same-tree/)
*/
public boolean isSameTree(TreeNode p, TreeNode q) {
    if(p==null && q==null)
        return true;
    if(p==null || q==null)
        return false;
    return p.val==q.val && isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
}

/*
    278. PROBLEM DESCRIPTION (https://leetcode.com/problems/wildcard-matching/)
*/
public boolean isMatch(String s, String p) {
    char sArr[] = s.toCharArray(), pArr[] = p.toCharArray();
    int s_len = sArr.length, p_len = pArr.length;
    Boolean memo[][] = new Boolean[s_len+1][p_len];
    return helper(sArr, pArr, 0, 0, s_len, p_len, memo);
}
public boolean helper(char sArr[], char[] pArr, int s_index, int p_index, int s_len, int p_len, Boolean memo[][])
{
    if(s_index == s_len && p_index==p_len)
        return true;
    if((s_index==s_len && pArr[p_index]!='*') || p_index==p_len)
        return false;
    if(memo[s_index][p_index]!=null)
        return memo[s_index][p_index];
    char cur_s = s_index==s_len?' ':sArr[s_index], cur_p = pArr[p_index];
    boolean cur_bool_value = false;
    if(cur_s == cur_p || cur_p=='?')
        cur_bool_value = helper(sArr, pArr, s_index+1, p_index+1, s_len, p_len, memo);
    else if(cur_p=='*')
    {
        int new_p_index = p_index+1;
        while(new_p_index<p_len && pArr[new_p_index]=='*')
            new_p_index++;
        for(int i=s_index; i<=s_len; i++)
            cur_bool_value |= helper(sArr, pArr, i, new_p_index, s_len, p_len, memo);
    }
    return memo[s_index][p_index] = cur_bool_value;
}

/*
    279. PROBLEM DESCRIPTION (https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/)
*/
int preorder_idx;
public TreeNode buildTree(int[] preorder, int[] inorder) {
    HashMap<Integer, Integer> hmap = new HashMap<>();
    int n=inorder.length;
    preorder_idx = 0;
    for(int i=0; i<n; i++)
        hmap.put(inorder[i], i);
    return helper(hmap, inorder, preorder, 0, n-1);
}
public TreeNode helper(HashMap<Integer, Integer> hmap, int inorder[], int preorder[], int inorder_start_idx, int inorder_end_idx)
{
    if(inorder_start_idx>inorder_end_idx)
        return null;
    int cur_num = preorder[preorder_idx];
    int mid_point = hmap.get(cur_num);
    preorder_idx++;
    TreeNode root = new TreeNode(cur_num);
    root.left = helper(hmap, inorder, preorder, inorder_start_idx, mid_point-1);
    root.right = helper(hmap, inorder, preorder, mid_point+1, inorder_end_idx);
    return root;
}

/*
    280. PROBLEM DESCRIPTION (https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/)
*/
int postorder_idx;
public TreeNode buildTree(int[] inorder, int[] postorder) {
    int n=inorder.length;
    HashMap<Integer, Integer> hmap = new HashMap<>();
    for(int i=0;i<n;i++)
        hmap.put(inorder[i], i);
    postorder_idx = n-1;
    return helper(hmap, postorder, 0, n-1);
}
public TreeNode helper(HashMap<Integer, Integer> hmap, int postorder[], int inorder_start_idx, int inorder_end_idx)
{
    if(inorder_start_idx>inorder_end_idx)
        return null;
    int cur_num = postorder[postorder_idx--];
    int mid_point = hmap.get(cur_num);
    TreeNode root = new TreeNode(cur_num);
    root.right = helper(hmap, postorder, mid_point+1, inorder_end_idx);
    root.left = helper(hmap, postorder, inorder_start_idx, mid_point-1);
    return root;
}

public static void main(String args[])
{
    Scanner in = new Scanner(System.in);
    System.out.println("Entered Main");
}

}