## START OF CLASS OBJECTS
from collections import deque, Counter
from collections import defaultdict
import re
import heapq
import math
from string import ascii_lowercase

class ListNode:
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next

class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Node:
    def __init__(self, x: int, next: 'Node' = None, random: 'Node' = None):
        self.val = int(x)
        self.next = next
        self.random = random

## END OF CLASS OBJECTS

'''
    1. PROBLEM DESCRIPTION (https://leetcode.com/problems/two-sum/)
'''
def twoSum(self, nums: List[int], target: int) -> List[int]:
    mymap = dict()
    for idx, num in enumerate(nums):
        if (target-num) in mymap:
            return list([mymap.get(target-num), idx])
        mymap[num] = idx
    return list([-1,-1])

'''
    2. PROBLEM DESCRIPTION (https://leetcode.com/problems/add-two-numbers/)
'''
def addTwoNumbers(self, l1: Optional[ListNode], l2: Optional[ListNode]) -> Optional[ListNode]:
    dummyhead = ListNode(0)
    temphead =  dummyhead
    carry = 0
    while l1 or l2 or carry:
        l1_val = l1.val if l1 else 0
        l2_val = l2.val if l2 else 0
        total = l1_val+l2_val+carry
        dummyhead.next = ListNode(total%10)
        dummyhead = dummyhead.next
        if l1:
            l1 = l1.next
        if l2:
            l2 = l2.next
        carry  = total // 10
        return temphead.next

'''
    3. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-substring-without-repeating-characters/)
'''
def lengthOfLongestSubstring(self, s: str) -> int:
    hmap = dict()
    max_len, cur_end = 0, -1
    for idx, cur_c in enumerate(s):
        cur_end = max(cur_end, hmap.get(cur_c, -1))
        max_len = max(max_len, idx - cur_end)
        hmap[cur_c] = idx
    return max_len

'''
    4. PROBLEM DESCRIPTION (https://leetcode.com/problems/reverse-integer/)
'''
def reverse(self, x: int) -> int:
    rev = 0
    
    if(x < 0):
        sign = -1
    else:
        sign = 1
    x = abs(x)
    while(x > 0):
        last = x % 10
        rev = rev * 10 + last
        x = x // 10
    
    final_result = rev * sign
    if -2**31 <= final_result <= 2**31 - 1:
        return final_result
    else:
        return 0

'''
 5. PROBLEM DESCRIPTION (https://leetcode.com/problems/string-to-integer-atoi/)
'''
def myAtoi(self, s: str) -> int:
    n, idx, result, sgn = len(s), 0, 0, 1
    while(idx<n and s[idx]==' '):
        idx+=1
    if(idx<n and s[idx] in "+-"):
        sgn = (-1 if s[idx]=='-' else 1)
        idx+=1
    while(idx<n):
        cur_c = s[idx]
        idx += 1
        if not(cur_c.isdigit()):
            return result * sgn
        result = result*10 + int(cur_c)
        if result*sgn >= 2**31:
            return 2**31 - 1
        if result*sgn < -2**31:
            return -2**31
    return result*sgn

'''
    6. PROBLEM DESCRIPTION (https://leetcode.com/problems/palindrome-number/)
'''
def isPalindrome(self, x: int) -> bool:
    str_x = str(x)
    if str_x[::-1] == str_x:
        return True
    return False

'''
    7. PROBLEM DESCRIPTION (https://leetcode.com/problems/integer-to-roman/)
'''
def intToRoman(self, num: int) -> str:
    keymap = [1, 4, 5, 9, 10, 40, 50, 90, 100, 400, 500, 900, 1000]
    valmap = ["I", "IV", "V", "IX", "X", "XL", "L", "XC", "C", "CD", "D", "CM", "M"]
    idx = len(keymap)-1
    s = ""
    while num>0:
        if num>=keymap[idx]:
            s += valmap[idx]
            num -= keymap[idx]
        else:
            idx -= 1
    return s

'''
    8. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-common-prefix/)
'''
def longestCommonPrefix(self, strs: List[str]) -> str:
    idx = 0
    while idx<len(strs[0]):
        cur_c = strs[0][idx]
        for str_itr in range(0, len(strs)):
            if( idx >= len(strs[str_itr]) or strs[str_itr][idx] != cur_c ):
                return strs[0][:idx]
        idx+=1
    return strs[0]

'''
    9. PROBLEM DESCRIPTION (https://leetcode.com/problems/valid-parentheses/)
'''
def isValid(self, s: str) -> bool:
    stck = []
    for c in s:
        if c=='[':
            stck.append(']')
        elif c == '{':
            stck.append('}')
        elif c == '(':
            stck.append(')')
        else:
            if not stck:
                return False
            p = stck.pop()
            if p!=c:
                return False
    return len(stck)==0

'''
    10. PROBLEM DESCRIPTION (https://leetcode.com/problems/merge-two-sorted-lists/)
'''
def mergeTwoLists(self, list1: Optional[ListNode], list2: Optional[ListNode]) -> Optional[ListNode]:
    dummylist = ListNode(0)
    dummylist.next = list1
    head = dummylist
    while dummylist.next and list2:
        if dummylist and dummylist.next.val > list2.val:
            temp = dummylist.next
            nextlist2 = list2.next
            dummylist.next = list2
            list2.next = temp
            list2 = nextlist2
        dummylist = dummylist.next
    if list2:
        dummylist.next = list2
    return head.next

'''
    11. PROBLEM DESCRIPTION (https://leetcode.com/problems/remove-duplicates-from-sorted-array/)
'''
def removeDuplicates(self, nums: List[int]) -> int:
    cur_ptr = 1
    for idx in range(1, len(nums)):
        if nums[idx] != nums[idx-1]:
            nums[cur_ptr] = nums[idx]
            cur_ptr+=1
    return cur_ptr

'''
    12. PROBLEM DESCRIPTION (https://leetcode.com/problems/remove-element/)
'''
def removeElement(self, nums: List[int], val: int) -> int:
    cur_ptr = 0
    for idx in range(0, len(nums)):
        if nums[idx] != val:
            nums[cur_ptr] = nums[idx]
            cur_ptr += 1
    return cur_ptr

'''
    13. PROBLEM DESCRIPTION (https://leetcode.com/problems/count-and-say/)
'''
def countAndSay(self, n: int) -> str:
    if n == 1:
        return "1"
    prev_string = self.countAndSay(n-1)
    result = ""
    cur_idx = 0
    while(cur_idx<len(prev_string)):
        cur_c = prev_string[cur_idx]
        count_c = 0
        while cur_idx<len(prev_string) and cur_c == prev_string[cur_idx]:
            cur_idx +=1
            count_c += 1
        result += str(count_c) + cur_c
    return result

'''
    14. PROBLEM DESCRIPTION (https://leetcode.com/problems/search-insert-position/)
'''
def searchInsert(self, nums: List[int], target: int) -> int:
    lb, ub = 0, len(nums)
    while lb<ub:
        mid = lb + (ub-lb)//2
        if nums[mid] > target:
            ub = mid
        elif nums[mid] < target:
            lb = mid+1
        else:
            return mid
    return lb

'''
    15. PROBLEM DESCRIPTION (https://leetcode.com/problems/plus-one/)
'''
def plusOne(self, digits: List[int]) -> List[int]:
    for i in range(len(digits)-1,-1, -1):
        if digits[i] !=9:
            digits[i]+=1
            return digits
        digits[i] = 0
    return [1]+digits

'''
    16. PROBLEM DESCRIPTION (https://leetcode.com/problems/sqrtx/)
'''
def mySqrt(self, x: int) -> int:
    lb, ub = 0, max(1,x//2)
    while lb < ub:
        mid = lb + (ub-lb)//2
        if mid*mid<=x and (mid+1)*(mid+1)>x:
            return mid
        elif mid*mid>x:
            ub = mid-1
        else:
            lb = mid+1
    return lb

'''
    17. PROBLEM DESCRIPTION (https://leetcode.com/problems/length-of-last-word/)
'''
def lengthOfLastWord(self, s: str) -> int:
    end_idx, result = len(s)-1, 0
    while end_idx>=0 and s[end_idx] == ' ':
        end_idx-=1
    while end_idx>=0 and s[end_idx] != ' ':
        result += 1
        end_idx -= 1
    return result

'''
    18. PROBLEM DESCRIPTION (https://leetcode.com/problems/add-binary/)
'''
def addBinary(self, a: str, b: str) -> str:
    #bin(int(a,2)+int(b,2))[2:]
    result, max_len, index, carry = "", max(len(a), len(b)), 0, 0
    for index in range(max_len):
        cur_a = int(a[len(a)-index-1]) if index < len(a) else 0
        cur_b = int(b[len(b)-index-1]) if index < len(b) else 0
        cur_sum = cur_a + cur_b + carry
        if cur_sum % 2 == 0:
            result = '0'+ result
        else:
            result = '1' + result
        carry = cur_sum>1
    return result if carry==0 else "1"+result

'''
    19. PROBLEM DESCRIPTION (https://leetcode.com/problems/climbing-stairs/)
'''
def climbStairs(self, n: int) -> int:
    prev_1, prev_2 = 1, 1
    for _ in range(2,n+1):
        prev_2, prev_1 = prev_1, prev_1+prev_2
    return prev_1

'''
    20. PROBLEM DESCRIPTION (https://leetcode.com/problems/merge-sorted-array/)
'''
def merge(self, nums1: List[int], m: int, nums2: List[int], n: int) -> None:
    """
    Do not return anything, modify nums1 in-place instead.
    """
    index, index1, index2 = m+n-1, m-1, n-1
    while index2 >= 0:
        if index1<0 or nums2[index2] >= nums1[index1]:
            nums1[index] = nums2[index2]
            index2 -= 1
        else:
            nums1[index] = nums1[index1]
            index1 -= 1
        index -= 1

'''
    21. PROBLEM DESCRIPTION (https://leetcode.com/problems/single-number/)
'''
def singleNumber(self, nums: List[int]) -> int:
    xor_val = 0
    for x in nums:
        xor_val ^= x
    return xor_val

'''
    22. PROBLEM DESCRIPTION (https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)
'''
def maxProfit(self, prices: List[int]) -> int:
    cur_min,cur_max = prices[0], 0
    for price in prices[1:]:
        cur_max = max(cur_max, price - cur_min)
        cur_min = min(cur_min, price)
    return cur_max

'''
    23. PROBLEM DESCRIPTION (https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/)
'''
def maxProfit(self, prices: List[int]) -> int:
    profit = 0
    for idx in range(1, len(prices)):
        profit += max(0, prices[idx]- prices[idx-1])
    return profit

'''
    24. PROBLEM DESCRIPTION (https://leetcode.com/problems/valid-palindrome/)
'''
def isPalindrome(self, s: str) -> bool:
    clean_s = re.sub(r"[^a-zA-Z0-9]", "", s).lower()
    return clean_s == clean_s[::-1]

'''
    25. PROBLEM DESCRIPTION (https://leetcode.com/problems/implement-strstr/)
'''
def strStr(self, haystack: str, needle: str) -> int:
    len_needle = len(needle)
    for idx in range(0, len(haystack) - len_needle+1):
        if needle == haystack[idx:idx+len(needle)]:
            return idx
    return -1

'''
    26. PROBLEM DESCRIPTION (https://leetcode.com/problems/permutations/)
'''
def permute(self, nums: List[int]) -> List[List[int]]:
    result = []

    def swap(nums: List[int], i : int, j: int) -> None:
        nums[i], nums[j] = nums[j], nums[i]

    def permute_helper(pos_idx: int, nums: List[int], result: List[List[int]]) ->   None:
        if pos_idx == len(nums)-1:
            result.append(list(nums))
            return
        for idx in range(pos_idx, len(nums)):
            swap(nums, pos_idx, idx)
            permute_helper(pos_idx+1, nums, result)
            swap(nums, pos_idx, idx)

    permute_helper(0, nums, result)
    return result

'''
    27. PROBLEM DESCRIPTION (https://leetcode.com/problems/permutations-ii/)
'''
def permuteUnique(self, nums: List[int]) -> List[List[int]]:
    def helper(cur_pos: int, nums: List[int], result: List[List[int]], cur_list: List[int], visited: List[bool]):
        if cur_pos == len(nums):
            result.append(cur_list[:])
            return
        for idx in range(0, len(nums)):
            if not visited[idx] and ((idx==0) or (nums[idx]!=nums[idx-1]) or (nums[idx]==nums[idx-1] and not visited[idx-1])):
                visited[idx] = True
                cur_list.append(nums[idx])
                helper(cur_pos+1, nums, result, cur_list, visited)
                cur_list.pop()
                visited[idx] = False
    
    nums.sort()
    cur_list, result, visited = [], [], [False]*len(nums)
    helper(0, nums, result, cur_list, visited)
    return result

'''
    28. PROBLEM DESCRIPTION (https://leetcode.com/problems/multiply-strings/)
'''
def multiply(self, num1: str, num2: str) -> str:
    idx1, result = len(num1)-1, [0]*(len(num1)+len(num2))
    while idx1>=0:
        idx2 = len(num2)-1
        while idx2>=0:
            cur_product = int(num1[idx1]) * int(num2[idx2])
            result[idx1+idx2+1] += cur_product%10
            result[idx1+idx2] += cur_product//10
            idx2 -= 1
        idx1 -= 1
    carry = 0
    for i in range(len(result)-1,-1,-1):
        result[i] += carry
        carry = result[i]//10
        result[i] %= 10
    idx = 0
    while idx<len(result)-1 and result[idx] == 0:
        idx +=1
    result = result[idx:]
    return "".join([str(x) for x in result])

'''
    29. PROBLEM DESCRIPTION (http://leetcode.com/problems/generate-parentheses/)
'''
def generateParenthesis(self, n: int) -> List[str]:
    def helper(cur_pos: int, open_brac: int, result: List[str], cur_list: str, n: int):
        if cur_pos == n:
            result.append(cur_list)
            return
        if n-cur_pos > open_brac:
            cur_list +="("
            helper(cur_pos+1, open_brac+1, result, cur_list, n)
            cur_list = cur_list[:-1]
        if open_brac >0:
            cur_list += ")"
            helper(cur_pos+1, open_brac-1, result, cur_list, n)
            cur_list = cur_list[:-1]
    
    cur_list, result = "", []
    helper(0,0,result, cur_list,2*n)
    return result

'''
    30. PROBLEM DESCRIPTION (https://leetcode.com/problems/combination-sum/)
'''
def combinationSum(self, candidates: List[int], target: int) -> List[List[int]]:
    def helper(cur_idx: int, candidates: List[int], sum_left: int, result: List[List[int]], cur_list: List[int]):
        if sum_left == 0:
            result.append(cur_list[:])
            return
        if cur_idx == len(candidates):
            return
        if sum_left >= candidates[cur_idx]:
            cur_list.append(candidates[cur_idx])
            helper(cur_idx, candidates, sum_left-candidates[cur_idx], result, cur_list)
            cur_list.pop()
        helper(cur_idx+1, candidates, sum_left, result, cur_list)
    
    
    result, cur_list = [], []
    candidates.sort()
    helper(0, candidates, target, result, cur_list)
    return result

'''
    31. PROBLEM DESCRIPTION (https://leetcode.com/problems/combination-sum-ii/)
'''
def combinationSum2(self, candidates: List[int], target: int) -> List[List[int]]:
    def helper(cur_idx: int, sum_left: int, cur_list: List[int]):
        if sum_left == 0:
            result.append(cur_list[:])
            return
        for i in range(cur_idx, len(candidates)):
            if candidates[i]>sum_left:
                break
            if i>cur_idx and candidates[i]==candidates[i-1]:
                continue
            cur_list.append(candidates[i])
            helper(i+1, sum_left-candidates[i], cur_list)
            cur_list.pop()

    result = []
    candidates.sort()
    helper(0, target, [])
    return result

'''
    32. PROBLEM DESCRIPTION (https://leetcode.com/problems/valid-sudoku/)
'''
def isValidSudoku(self, board: List[List[str]]) -> bool:
    rowflag, colflag, subboardflag = [set() for _ in range(0,9)], [set() for _ in range(0,9)], [set() for _ in range(0,9)]
    for row_idx in range(0,9):
        for col_idx in range(0,9):
            cur_val = board[row_idx][col_idx]
            if cur_val == '.':
                continue
            if cur_val in rowflag[row_idx] or cur_val in colflag[col_idx] or cur_val in subboardflag[(row_idx//3)*3 + col_idx//3]:
                return False
            colflag[col_idx].add(cur_val)
            rowflag[row_idx].add(cur_val)
            subboardflag[(row_idx//3)*3 + col_idx//3].add(cur_val)
    return True

'''
    33. PROBLEM DESCRIPTION (https://leetcode.com/problems/sudoku-solver/)
'''
def solveSudoku(self, board: List[List[str]]) -> None:
    """
    Do not return anything, modify board in-place instead.
    """
    def placeexisting():
        emptylist = []
        for row_idx in range(9):
            for col_idx in range(9):
                c = board[row_idx][col_idx]
                if c == '.':
                    emptylist.append((row_idx, col_idx))
                    continue
                rowflag[row_idx].add(c)
                colflag[col_idx].add(c)
                subblockflag[(row_idx//3)*3 + col_idx//3].add(c)
        return emptylist

    def fillboard(cur_idx: int):
        if cur_idx == len(emptylist):
            return True
        cur_row, cur_col = emptylist[cur_idx]
        subblock_idx = (cur_row//3)*3+cur_col//3
        c = board[cur_row][cur_col]
        for idx_c in "123456789":
            if idx_c in rowflag[cur_row] or idx_c in colflag[cur_col] or idx_c in subblockflag[subblock_idx]:
                continue
            rowflag[cur_row].add(idx_c)
            colflag[cur_col].add(idx_c)
            subblockflag[subblock_idx].add(idx_c)
            board[cur_row][cur_col] = idx_c
            if fillboard(cur_idx+1):
                return True
            rowflag[cur_row].remove(idx_c)
            colflag[cur_col].remove(idx_c)
            subblockflag[subblock_idx].remove(idx_c)
            board[cur_row][cur_col] = '.'
        return False
    rowflag, colflag, subblockflag = [set() for _ in range(9)], [set() for _ in range(9)], [set() for _ in range(9)]
    emptylist = placeexisting()
    fillboard(0)

'''
    34. PROBLEM DESCRIPTION (https://leetcode.com/problems/3sum/)
'''
def threeSum(self, nums: list[int]) -> list[list[int]]:
    nums.sort()
    result = []
    for i in range(len(nums)-2):
        if i>0 and nums[i] == nums[i-1]:
            continue
        k = len(nums)-1
        for j in range(i+1, len(nums)-1):
            if j>=k:
                break
            if (j>i+1 and nums[j] == nums[j-1]):
                continue
            sum_2 = nums[i]+ nums[j]
            while k>j+1 and sum_2 + nums[k] > 0:
                k-=1
            if sum_2 + nums[k] == 0:
                result.append([nums[i], nums[j], nums[k]])
    return result

'''
    34_2. PROBLEM DESCRIPTION (https://leetcode.com/problems/3sum-closest/)
'''
def threeSumClosest(self, nums: List[int], target: int) -> int:
    nums.sort()
    closest = nums[0]+nums[1]+nums[2]
    for i in range(len(nums)):
        lb, ub = i+1, len(nums)-1
        while(lb<ub):
            cur_sum = nums[i]+nums[lb]+nums[ub]
            if abs(cur_sum-target) < abs(closest-target):
                closest = cur_sum
            if cur_sum == target:
                return target
            if cur_sum < target:
                lb +=1
            else:
                ub -=1
    return closest

'''
    35. PROBLEM DESCRIPTION (https://leetcode.com/problems/letter-combinations-of-a-phone-number/)
'''
def letterCombinations(self, digits: str) -> List[str]:
    result = [""]
    phone_dict = ["abc","def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"]
    def helper(idx: int)-> None:
        if idx == len(digits):
            return
        nonlocal result
        c = digits[idx]
        newresult = []
        for cur_cand in result:
            for cur_c in phone_dict[int(c)-2]:
                newresult.append(cur_cand+cur_c)
        result = newresult
        helper(idx+1)
    helper(0)
    return result

'''
    36. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-valid-parentheses/)
'''
def longestValidParentheses(self, s: str) -> int:
    s_len, dp = len(s), [0]*(len(s)+1)
    cur_max, global_max = 0, 0
    for i in range(2, s_len+1):
        cur_max = 0
        if s[i-1]==')':
            if s[i-2] == '(':
                cur_max = 2+dp[i-2]
            if i-2-dp[i-1]!=-1 and s[i-2-dp[i-1]]=='(':
                cur_max = max(cur_max, 2+dp[i-1]+dp[i-2-dp[i-1]])
            
        dp[i] = cur_max
        global_max = max(global_max, cur_max)
    return global_max

def longestValidParentheses(self, s: str) -> int:
    stck, result = [-1], 0
    for i in range(len(s)):
        if s[i] == '(':
            stck.append(i)
        else:
            stck.pop()
            if not stck:
                stck.append(i)
            else:
                result = max(result, i-stck[-1])

    return result

'''
    37. PROBLEM DESCRIPTION (https://leetcode.com/problems/decode-ways/)
'''
def numDecodings(self, s: str) -> int:
    num_ways_prev, num_ways = 0, 1
    for i in range(len(s)):
        cur_ways = 0
        if s[i]!='0':
            cur_ways = num_ways
        if i>=1 and (s[i-1]=='1' or (s[i-1]=='2' and s[i]<'7')):
            cur_ways += num_ways_prev
        num_ways_prev, num_ways = num_ways, cur_ways
    return num_ways

'''
    38. PROBLEM DESCRIPTION (https://leetcode.com/problems/sum-of-mutated-array-closest-to-target/)
'''
def findBestValue(self, arr: list[int], target: int) -> int:
    arr.sort()
    for idx in range(len(arr)):
        cur_total = (len(arr)-idx)*arr[idx]
        if cur_total > target:
            mid_val = math.ceil(target/(len(arr)-idx) - 0.5)
            return mid_val
        target -= arr[idx]
    return arr[-1]

def findBestValue(self, arr: list[int], target: int) -> int:
    def sumhelper(arr, potential_num):
        total = 0
        for x in arr:
            total += min(x, potential_num)
        return total
    lb, ub = 1, 0
    for x in arr:
        ub = max(x, ub)
    while lb<ub:
        mid = int((lb+ub)/2)
        if sumhelper(arr, mid) >= target:
            ub = mid
        else:
            lb = mid+1
    potential_lower = target - sumhelper(arr, lb-1)
    potential_higher = sumhelper(arr, lb) - target

    return lb-1 if potential_lower<=potential_higher else lb

'''
    39. PROBLEM DESCRIPTION (https://leetcode.com/problems/happy-number/)
'''
def isHappy(self, n: int) -> bool:
    fast, tracker, tracker_idx, skipbool =  n, [n], 0, False
    while n!=1:
        slow = tracker[tracker_idx]
        fast = 0
        while n>0:
            modval = n%10
            fast += modval**2
            n //= 10
        if fast == slow:
            return False
        tracker.append(fast)
        if skipbool:
            tracker_idx += 1
        skipbool = not skipbool
        n = fast
    return True

'''
    40. PROBLEM DESCRIPTION (https://leetcode.com/problems/binary-tree-inorder-traversal/)
'''
def inorderTraversal(self, root: TreeNode | None) -> list[int]:
    stck, result, cur_node = [], [] , root
    while cur_node or len(stck)>0:
        while cur_node:
            stck.append(cur_node)
            cur_node = cur_node.left
        cur_node = stck.pop()
        result.append(cur_node.val)
        cur_node = cur_node.right
    return result

'''
    41. PROBLEM DESCRIPTION (https://leetcode.com/problems/delete-nodes-and-return-forest/)
'''
def delNodes(self, root: Optional[TreeNode], to_delete: List[int]) -> List[TreeNode]:
    result = []
    to_delete = set(to_delete)
    def helper(root, to_delete, result):
        if not root:
            return
        root.left = helper(root.left, to_delete, result)
        root.right = helper(root.right, to_delete, result)
        to_delete_cur_node = root.val in to_delete
        if to_delete_cur_node:
            if root.right:
                result.append(root.right)
            if root.left:
                result.append(root.left)
            return None
        return root
    if helper(root, to_delete, result):
        result.append(root)
    return result

'''
    42. PROBLEM DESCRIPTION (https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/)
'''
def lowestCommonAncestor(self, root: 'TreeNode', p: 'TreeNode', q: 'TreeNode') -> 'TreeNode':
    if not root:
        return root
    if root == p or root == q:
        return root
    leftAncestor, rightAncestor = self.lowestCommonAncestor(root.left, p, q), self.lowestCommonAncestor(root.right, p, q)
    if leftAncestor and rightAncestor:
        return root
    return leftAncestor if leftAncestor else rightAncestor

'''
    43. PROBLEM DESCRIPTION (https://leetcode.com/problems/subarray-sum-equals-k/)
'''
def subarraySum(self, nums: List[int], k: int) -> int:
    hmap, cur_sum, result = {0:1}, 0, 0
    for x in nums:
        cur_sum += x
        result += hmap.get(cur_sum-k, 0)
        hmap[cur_sum] = hmap.get(cur_sum,0)+1
    return result

'''
    44. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximum-subarray/)
'''
def maxSubArray(self, nums: list[int]) -> int:
    cur_max, cur_sum = nums[0], 0
    for x in nums:
        cur_sum += x
        cur_max = max(cur_max, cur_sum)
        cur_sum = max(0, cur_sum)
    return cur_max

'''
    45. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-palindromic-substring)
'''
def longestPalindrome(self, s: str) -> str:
    def expandFromCenter(s, i, cur_max):
        left, right = i, i
        while left>-1 and right<len(s) and s[left]==s[right]:
            left -=1
            right+=1
        
        if right-left-1 > len(cur_max):
            cur_max = s[left+1:right]
        left, right = i, i+1
        while left>-1 and right<len(s) and s[left]==s[right]:
            left-=1
            right+=1
        
        if right-left-1 > len(cur_max):
            cur_max = s[left+1:right]
        return cur_max
    
    cur_max = ""
    for i in range(len(s)):
        cur_max = expandFromCenter(s, i, cur_max)
    return cur_max

'''
    46. PROBLEM DESCRIPTION (https://leetcode.com/problems/remove-nth-node-from-end-of-list/)
'''
def removeNthFromEnd(self, head: ListNode | None, n: int) -> ListNode | None:
    dummy_head = ListNode(0, head)
    fast, slow = dummy_head, dummy_head
    for i in range(n):
        fast = fast.next
    while fast.next:
        fast = fast.next
        slow = slow.next
    slow.next = slow.next.next
    return dummy_head.next

'''
    47. PROBLEM DESCRIPTION (https://leetcode.com/problems/container-with-most-water/)
'''
def maxArea(self, height: list[int]) -> int:
    left, right, result = 0, len(height)-1, 0
    while left<right:
        cur_vol = (right-left)*min(height[left], height[right])
        result = max(result, cur_vol)
        if height[left] < height[right]:
            left+=1
        else:
            right-=1
    return result

'''
    48. PROBLEM DESCRIPTION (https://leetcode.com/problems/sort-colors/)
'''
def sortColors(self, nums: list[int]) -> None:
    """
    Do not return anything, modify nums in-place instead.
    """
    boundary1, boundary2 = 0, 0
    for x in nums:
        if x == 0:
            boundary1+=1
            boundary2+=1
        elif x == 1:
            boundary2+=1
    for i in range(boundary1):
        nums[i] = 0
    for i in range(boundary1, boundary2):
        nums[i] = 1
    for i in range(boundary2, len(nums)):
        nums[i] = 2

'''
    49. PROBLEM DESCRIPTION (https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/)
'''
def searchRange(self, nums: list[int], target: int) -> list[int]:
    left, right = 0, len(nums)-1
    while left < right:
        mid = (left+right)//2
        if nums[mid]>=target:
            right = mid
        else:
            left = mid + 1
    if left==len(nums) or nums[left]!=target:
        return [-1,-1]

    start_pos, right = left, len(nums)-1
    while left < right:
        mid = (left+right+1)//2
        if nums[mid] == target:
            left = mid
        else:
            right = mid-1
    return [start_pos, left]

'''
    50. PROBLEM DESCRIPTION (https://leetcode.com/problems/copy-list-with-random-pointer/)
'''
def copyRandomList(self, head: 'Optional[Node]') -> 'Optional[Node]':
    def duplicate_nodes(head):
        while head:
            new_node = Node(head.val, head.next, None)
            head.next = new_node
            head = new_node.next
    
    def assign_random_ptr(head):
        while head:
            added_node = head.next
            added_node.random = head.random.next if head.random else None
            head = added_node.next
    
    def reassign_next_ptr(head, dummy_head):
        while head:
            dummy_head.next = head.next
            head.next = head.next.next
            dummy_head = dummy_head.next
            head = head.next
            
    dummy_head=Node(0)
    duplicate_nodes(head)
    assign_random_ptr(head)
    reassign_next_ptr(head, dummy_head)
    return dummy_head.next

'''
    51. PROBLEM DESCRIPTION (https://leetcode.com/problems/daily-temperatures/)
'''
def dailyTemperatures(self, temperatures: list[int]) -> list[int]:
    stck, result = [], [0]*len(temperatures)
    for i in range(len(temperatures)):
        cur_temp = temperatures[i]
        while stck and temperatures[stck[-1]]<cur_temp:
            popped_day = stck.pop()
            result[popped_day] = i - popped_day
        stck.append(i)
    return result

'''
    52. PROBLEM DESCRIPTION (https://leetcode.com/problems/invert-binary-tree/)
'''
def invertTree(self, root: TreeNode | None) -> TreeNode | None:
    if not root:
        return None
    lefttree = self.invertTree(root.right)
    root.right = self.invertTree(root.left)
    root.left = lefttree
    return root

'''
    53. PROBLEM DESCRIPTION (https://leetcode.com/problems/linked-list-cycle/)
'''
def hasCycle(self, head: Optional[ListNode]) -> bool:
    slow_ptr, fast_ptr = head, head
    while fast_ptr and fast_ptr.next:
        fast_ptr = fast_ptr.next.next
        slow_ptr = slow_ptr.next
        if slow_ptr == fast_ptr:
            return True
    return False

'''
    54. PROBLEM DESCRIPTION (https://leetcode.com/problems/linked-list-cycle-ii/)
'''
def detectCycle(self, head: Optional[ListNode]) -> Optional[ListNode]:
    fast, slow = head, head
    while fast and fast.next:
        fast = fast.next.next
        slow = slow.next
        if fast == slow:
            break
    if not fast or not fast.next:
        return None

    slow = head
    while slow!=fast:
        slow=slow.next
        fast=fast.next
    return slow

'''
    55. PROBLEM DESCRIPTION (https://leetcode.com/problems/palindrome-linked-list/)
'''
def isPalindrome(self, head: ListNode | None) -> bool:
    slow, fast = head, head
    while fast and fast.next:
        fast = fast.next.next
        slow = slow.next
    fast = slow
    prev = None
    while fast:
        temp = fast.next
        fast.next = prev
        prev = fast
        fast = temp
    slow = head
    while prev:
        if prev.val!=slow.val:
            return False
        prev = prev.next
        slow = slow.next
    return True


'''
    56. PROBLEM DESCRIPTION (https://leetcode.com/problems/majority-element/)
'''
def majorityElement(self, nums: list[int]) -> int:
    cur_num, cur_count = nums[0], 1
    for x in nums[1:]:
        if x == cur_num:
            cur_count+=1
        else:
            if cur_count == 0:
                cur_num = x
                cur_count = 1
            else:
                cur_count-=1
    return cur_num

'''
    57. PROBLEM DESCRIPTION (https://leetcode.com/problems/kth-largest-element-in-an-array/)
'''

def findKthLargest(self, nums: list[int], k: int) -> int:
    myheap = nums[:k]
    heapq.heapify(myheap)
    for x in nums[k:]:
        heapq.heappush(myheap,x)
        heapq.heappop(myheap)
    return myheap[0]

def findKthLargest(self, nums: list[int], k: int) -> int:
    max_val, min_val = nums[0], nums[0]
    for x in nums:
        max_val = max(max_val, x)
        min_val = min(min_val, x)
    
    count_list = [0]*(max_val-min_val+1)
    for x in nums:
        count_list[x-min_val]+=1
    for x in range(max_val-min_val, -1, -1):
        k -= count_list[x]
        if k<=0:
            return x+min_val
    return min_val

def findKthLargest(self, nums: list[int], k: int) -> int:
    def getpivot(nums, lb, ub):
        pivot, lower, same, index = nums[ub], 0, 0, lb
        while index < ub:
            if nums[index] > pivot:
                nums[index], nums[lb+lower] = nums[lb+lower], nums[index]
                if nums[index]==pivot:
                    index-=1
                    same-=1
                lower+=1
            elif nums[index] == pivot:
                nums[index], nums[lb+lower+same] = nums[lb+lower+same], nums[index]
                same+=1
            index+=1
        nums[ub], nums[lb+lower+same] = nums[lb+lower+same], nums[ub]
        return lower+lb-1, same+1; 


    def quickselect(nums, lb, ub, k):
        pivot_bdry, pivot_same = getpivot(nums, lb, ub)

        if k>pivot_bdry and k<=pivot_bdry+pivot_same:
            return nums[pivot_bdry+pivot_same]
        if k<=pivot_bdry:
            return quickselect(nums, lb, pivot_bdry, k)
        else:
            return quickselect(nums, pivot_bdry+pivot_same+1, ub, k)

    return quickselect(nums, 0, len(nums)-1, k-1)

'''
    58. PROBLEM DESCRIPTION (https://leetcode.com/problems/merge-two-binary-trees/)
'''
def mergeTrees(self, root1: TreeNode | None, root2: TreeNode | None) -> TreeNode | None:
    if not root1:
        return root2
    if root2:
        root1.val += root2.val
        root1.left = self.mergeTrees(root1.left, root2.left)
        root1.right = self.mergeTrees(root1.right, root2.right)
    return root1

'''
    59. PROBLEM DESCRIPTION (https://leetcode.com/problems/game-of-life/)
'''
def gameOfLife(self, board: list[list[int]]) -> None:
    """
    Do not return anything, modify board in-place instead.
    """
    m, n, directions = len(board), len(board[0]), [(0,1), (1,0), (1,1), (-1,1), (-1,-1), (1,-1), (-1,0),(0,-1)]
    
    def count_neighbors(row, col):
        count=0
        for d in directions:
            new_row, new_col = row+d[0], col+d[1]
            if new_row>-1 and new_row<m and new_col>-1 and new_col<n and board[new_row][new_col]>0:
                count+=1
        return count
    
    def perform_transitions():
        for i in range(m):
            for j in range(n):
                count = count_neighbors(i, j)
                if board[i][j]:
                    if count <2:
                        board[i][j] = 2
                    elif count >3:
                        board[i][j] = 3
                else:
                    if count==3:
                        board[i][j]=-1
    
    def update_next_state():
        for i in range(m):
            for j in range(n):
                cur_num = board[i][j]
                if cur_num >= 2:
                    board[i][j] = 0
                elif cur_num == -1:
                    board[i][j] = 1
    
    perform_transitions()
    update_next_state()

'''
    60. PROBLEM DESCRIPTION (https://leetcode.com/problems/diameter-of-binary-tree/)
'''
def diameterOfBinaryTree(self, root: Optional[TreeNode]) -> int:
    self.result_max = 0
    def helper(root):
        if not root:
            return 0
        count_left, count_right = helper(root.left), helper(root.right)
        self.result_max = max(count_left+count_right, self.result_max)
        # print(root.val, count_left, count_right, result_max)
        return 1+max(count_left, count_right)
    helper(root)
    return self.result_max

'''
    61. PROBLEM DESCRIPTION (https://leetcode.com/problems/intersection-of-two-linked-lists/)
'''
def getIntersectionNode(self, headA: ListNode, headB: ListNode) -> Optional[ListNode]:
    ptr1, ptr2 = headA, headB
    while ptr1 is not ptr2:
        ptr1 = ptr1.next if ptr1 else headB
        ptr2 = ptr2.next if ptr2 else headA
    return ptr1

'''
    62. PROBLEM DESCRIPTION (https://leetcode.com/problems/reverse-linked-list/)
'''
def reverseList(self, head: ListNode | None) -> ListNode | None:
    prev=None
    while head:
        temp = head.next
        head.next = prev
        prev = head
        head = temp
    return prev

'''
    63. PROBLEM DESCRIPTION (https://leetcode.com/problems/house-robber/)
'''
def rob(self, nums: list[int]) -> int:
    prev, current = 0, nums[0]
    for x in nums[1:]:
        prev, current = current, max(current, prev+x)
    return current

'''
    64. PROBLEM DESCRIPTION (https://leetcode.com/problems/lru-cache/)
'''
class LRUCache:

    class Node:
        def __init__(self, key, value):
            self.key, self.value = key, value                                                                                    
            self.next, self.prev = None, None

    def __init__(self, capacity: int):
        self.cache, self.capacity = {}, capacity
        self.headnode, self.tailnode = self.Node(0,0), self.Node(0, 0)
        self.headnode.next, self.tailnode.prev = self.tailnode, self.headnode

    def get(self, key: int) -> int:
        if key not in self.cache:
            return -1
        mynode = self.cache[key]
        self.move_to_front(mynode)
        return mynode.value

    def put(self, key: int, value: int) -> None:
        if key in self.cache:
            mynode = self.cache[key]
            mynode.value = value
            self.move_to_front(mynode)
        else:
            if len(self.cache) == self.capacity:
                self.remove_node()
            mynode = self.Node(key, value)
            self.cache[key] = mynode
            self.add_to_front(mynode)
    
    def add_to_front(self, mynode):
        mynode.next, mynode.prev = self.headnode.next, self.headnode
        self.headnode.next.prev , self.headnode.next = mynode, mynode

    def remove_node(self):
        del self.cache[self.tailnode.prev.key]
        self.tailnode.prev = self.tailnode.prev.prev
        self.tailnode.prev.next = self.tailnode

    def move_to_front(self, node):
        node.prev.next, node.next.prev = node.next, node.prev
        node.next, node.prev = None, None
        self.add_to_front(node)

'''
    65. PROBLEM DESCRIPTION (https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/)
'''
def findDisappearedNumbers(self, nums: list[int]) -> list[int]:
    for i in range(len(nums)):
        index_value = abs(nums[i])-1
        if nums[index_value] > 0:
            nums[index_value] = 0-nums[index_value]
    
    result = []
    for i in range(len(nums)):
        if nums[i] > 0:
            result.append(i+1)
        else:
            nums[i] = 0-nums[i]
    return result

'''
    66. PROBLEM DESCRIPTION (https://leetcode.com/problems/target-sum/)
'''
def findTargetSumWays(self, nums: list[int], target: int) -> int:
        max_sum = sum(nums)
        dp_prev = [0]*max_sum + [1] + [0]*max_sum
        for i in range(len(nums)):
            dp_next = [0]*(2*max_sum+1)
            cur_num = nums[i]
            for j in range(cur_num, 2*max_sum+1):
                dp_next[j] +=  dp_prev[j-cur_num]
            for j in range(0, 2*max_sum+1-cur_num):
                dp_next[j] += dp_prev[j+cur_num]
            dp_prev = dp_next
        target_index = target+max_sum
        if target_index<0 or target_index>2*max_sum:
            return 0
        return dp_prev[target_index]

'''
    67. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximum-depth-of-binary-tree/)
'''
def maxDepth(self, root: TreeNode | None) -> int:
    if not root:
        return 0
    return 1 + max(self.maxDepth(root.left), self.maxDepth(root.right))

'''
    68. PROBLEM DESCRIPTION (https://leetcode.com/problems/flatten-binary-tree-to-linked-list/)
'''
def flatten(self, root: TreeNode | None) -> None:
    """
    Do not return anything, modify root in-place instead.
    """
    if not root:
        return
    if root.left:
        self.flatten(root.left)
        ptr = root.left
        while ptr.right:
            ptr = ptr.right
        ptr.right = root.right
        root.right = root.left
        root.left = None
        root = ptr
    self.flatten(root.right)

'''
    69. PROBLEM DESCRIPTION (https://leetcode.com/problems/subsets/)
'''
def subsets(self, nums: list[int]) -> list[list[int]]:
    self.result, self.cur_list = [], []
    def helper(index):
        if index == len(nums):
            self.result.append(self.cur_list[:])
            return
        helper(index+1)
        self.cur_list.append(nums[index])
        helper(index+1)
        self.cur_list = self.cur_list[:-1]
    helper(0)
    return self.result


'''
    70. PROBLEM DESCRIPTION (https://leetcode.com/problems/symmetric-tree/)
'''
def isSymmetric(self, root: TreeNode | None) -> bool:
    def helper(leftnode, rightnode):
        if bool(leftnode) ^ bool(rightnode):
            return False
        if not leftnode:
            return True
        if leftnode and leftnode.val!=rightnode.val:
            return False
        return helper(leftnode.left, rightnode.right) and helper(leftnode.right, rightnode.left) 
    return helper(root.left, root.right)

'''
    71. PROBLEM DESCRIPTION (https://leetcode.com/problems/subsets-ii/)
'''
def subsetsWithDup(self, nums: list[int]) -> list[list[int]]:
    self.result = []

    def helper(nums, start, cur_list):
        self.result.append(cur_list[:])
        for index in range(start, len(nums)):
            if(index>start and nums[index]==nums[index-1]):
                continue
            cur_list.append(nums[index])
            helper(nums, index+1, cur_list)
            cur_list.pop()

    nums.sort()
    helper(nums, 0, [])
    return self.result

'''
    72. PROBLEM DESCRIPTION (https://leetcode.com/problems/jump-game/)
'''
def canJump(self, nums: list[int]) -> bool:
    max_reached, to_reach, index = 0, len(nums)-1, 0
    while index<=max_reached and max_reached<to_reach:
        max_reached = max(max_reached, index+nums[index])
        index+=1
    return max_reached>=to_reach

'''
    73. PROBLEM DESCRIPTION (https://leetcode.com/problems/group-anagrams/)
'''
def groupAnagrams(self, strs: list[str]) -> list[list[str]]:
    mydict = defaultdict(list)
    for s in strs:
        sorted_str = "".join(sorted(s))
        mydict[sorted_str].append(s)
    return list(mydict.values())

'''
    74. PROBLEM DESCRIPTION (https://leetcode.com/problems/unique-paths/)
'''
def uniquePaths(self, m: int, n: int) -> int:
    dp = [1]*n
    for _ in range(1, m):
        for j in range(1, n):
            dp[j] += dp[j-1]
    return dp[n-1]

'''
    75. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-path-sum/)
'''
def minPathSum(self, grid: list[list[int]]) -> int:
    m, n, dp = len(grid), len(grid[0]), grid[0][:]
    for i in range(1, n):
        dp[i] += dp[i-1]
    for i in range(1,m):
        dp[0] += grid[i][0]
        for j in range(1, n):
            dp[j] = min(dp[j-1], dp[j])+grid[i][j]
    return dp[n-1] 

'''
    76. PROBLEM DESCRIPTION (https://leetcode.com/problems/binary-tree-level-order-traversal/)
'''
def levelOrder(self, root: TreeNode | None) -> list[list[int]]:
    result = []
    if not root:
        return result
    myqueue = deque([(root, 0)])
    while myqueue:
        popped_node, popped_lvl = myqueue.popleft()
        if popped_node.left:
            myqueue.append((popped_node.left, popped_lvl+1))
        if popped_node.right:
            myqueue.append((popped_node.right, popped_lvl+1))
        if popped_lvl == len(result):
            result.append([])
        result[popped_lvl].append(popped_node.val)
    return result

'''
    77. PROBLEM DESCRIPTION (https://leetcode.com/problems/validate-binary-search-tree/)
'''
def isValidBST(self, root: TreeNode | None) -> bool:
    def helper(root, lb, ub):
        if not root:
            return True
        if lb is not None and root.val<=lb:
            return False
        if ub is not None and root.val>=ub:
            return False
        return helper(root.left, lb, root.val) and helper(root.right, root.val, ub)
    return helper(root, None, None)

'''
    78. PROBLEM DESCRIPTION (https://leetcode.com/problems/word-search/)
'''
def exist(self, board: list[list[str]], word: str) -> bool:
    self.dir = [(0,1), (0,-1), (1, 0), (-1,0)]
    self.m, self.n = len(board), len(board[0])
    def helper(word_idx, row, col):
        if row<0 or row>=self.m or col<0 or col>=self.n or board[row][col] != word[word_idx]:
            return False
        if word_idx == len(word)-1:
            return True
        temp = board[row][col]
        board[row][col] = '#'
        isreached = False
        for d in self.dir:
            new_row, new_col = row+d[0], col+d[1]
            isreached |= helper(word_idx+1, new_row, new_col)
        board[row][col] = temp
        return isreached

    for i in range(self.m):
        for j in range(self.n):
            if helper(0, i, j):
                return True
    return False

'''
    79. PROBLEM DESCRIPTION (https://leetcode.com/problems/contains-duplicate/)
'''
def containsDuplicate(self, nums: list[int]) -> bool:
    myset = set()
    for x in nums:
        if x in myset:
            return True
        myset.add(x)
    return False


'''
    80. PROBLEM DESCRIPTION (https://leetcode.com/problems/count-primes/)
'''
def countPrimes(self, n: int) -> int:
    if n<3:
        return 0
    is_prime = [True] * n
    is_prime[0] = is_prime[1] = False
    upper_bound = math.isqrt(n)

    for i in range(2, upper_bound + 1):
        if is_prime[i]:
            for j in range(i * i, n , i):
                is_prime[j] = False

    return sum(is_prime)
    
'''
    81. PROBLEM DESCRIPTION (https://leetcode.com/problems/number-of-islands/)
'''
def numIslands(self, grid: List[List[str]]) -> int:
    m, n, result = len(grid), len(grid[0]), 0
    def helper(grid, row, col):
        if row<0 or col<0 or row>=m or col>=n or grid[row][col]!='1':
            return
        grid[row][col] = '0'
        helper(grid, row+1, col)
        helper(grid, row-1, col)
        helper(grid, row, col+1)
        helper(grid, row, col-1)
    for i in range(m):
        for j in range(n):
            if grid[i][j] == '1':
                result+=1
                helper(grid, i, j)
    return result

'''
    82. PROBLEM DESCRIPTION (https://leetcode.com/problems/find-peak-element/)
'''
def findPeakElement(self, nums: list[int]) -> int:
    left, right = 0, len(nums)-1
    while left<right:
        mid = (left+right)//2
        if nums[mid]>nums[mid+1]:
            right = mid
        else:
            left = mid+1
    return left

'''
    83. PROBLEM DESCRIPTION (https://leetcode.com/problems/fizz-buzz/)
'''
def fizzBuzz(self, n: int) -> list[str]:
    result = []
    for i in range(1, n+1):
        ans = ""
        if i%3 == 0:
            ans += "Fizz"
        if i%5 == 0:
            ans += "Buzz"
        if len(ans) == 0:
            ans = str(i)
        result.append(ans)
    return result

'''
    84. PROBLEM DESCRIPTION (https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/)
'''
def kthSmallest(self, matrix: list[list[int]], k: int) -> int:
    n = len(matrix)
    
    def get_rank(current_num):
        cur_count, col_index = 0, n-1
        for i in range(n):
            while col_index>-1 and matrix[i][col_index]>current_num:
                col_index-=1
            cur_count += col_index+1
        return cur_count

    
    lb, ub = matrix[0][0], matrix[n-1][n-1]
    while lb<ub:
        mid = (lb+ub)//2
        count_less_than_equal = get_rank(mid)
        if k <= count_less_than_equal:
            ub = mid
        else:
            lb = mid+1
    return lb

'''
    85. PROBLEM DESCRIPTION (https://leetcode.com/problems/odd-even-linked-list/)
'''
def oddEvenList(self, head: ListNode | None) -> ListNode | None:
    oddhead , evenhead = ListNode(), ListNode()
    evenhead_cpy , node_iter, i = evenhead, head, 1
    while node_iter:
        if i%2!=0:
            oddhead.next = node_iter
            oddhead = oddhead.next
        else:
            evenhead.next = node_iter
            evenhead = evenhead.next
        i+=1
        node_iter = node_iter.next
    evenhead.next = None
    oddhead.next = evenhead_cpy.next
    return head

'''
    86. PROBLEM DESCRIPTION (https://leetcode.com/problems/find-the-duplicate-number/)
'''
def findDuplicate(self, nums: list[int]) -> int:
    for x in nums:
        index_for_num = abs(x)-1
        if nums[index_for_num]<0:
            return index_for_num+1
        nums[index_for_num] = 0-nums[index_for_num]
    return -1

'''
    87. PROBLEM DESCRIPTION (https://leetcode.com/problems/valid-anagram/)
'''
def isAnagram(self, s: str, t: str) -> bool:
    freq_map = [0]*26
    ord_a = ord('a')
    for c in s:
        freq_map[ord(c)-ord_a]+=1
    for c in t:
        freq_map[ord(c)-ord_a]-=1
        if freq_map[ord(c)-ord_a]<0:
            return False
    for x in freq_map:
        if x!=0:
            return False
    return True

'''
    88. PROBLEM DESCRIPTION (https://leetcode.com/problems/product-of-array-except-self/)
'''
def productExceptSelf(self, nums: list[int]) -> list[int]:
    result , cur_prod, n= [1]*len(nums), 1, len(nums)
    for i in range(1, n):
        cur_prod *= nums[i-1]
        result[i] = cur_prod
    cur_prod = 1
    for i in range(n-2, -1, -1):
        cur_prod *= nums[i+1]
        result[i] *= cur_prod
    return result

'''
    89. PROBLEM DESCRIPTION (https://leetcode.com/problems/factorial-trailing-zeroes/)
'''
def trailingZeroes(self, n: int) -> int:
    result = 0
    while n!=0:
        n //= 5
        result += n
    return result

'''
    90. PROBLEM DESCRIPTION (https://leetcode.com/problems/basic-calculator-ii/)
'''
def calculate(self, s: str) -> int:
    self.operand_stck, self.operator_stck = [], []
    s_iter = 0

    def perform_operation():
        operand2, operand1 = self.operand_stck.pop(), self.operand_stck.pop()
        cur_operator = self.operator_stck.pop()
        result = 0
        if cur_operator == '+':
            result = operand1 + operand2
        elif cur_operator == '-':
            result = operand1 -  operand2
        elif cur_operator == '*':
            result = operand1 * operand2
        else:
            result = operand1 // operand2
        self.operand_stck.append(result)

    while s_iter < len(s):
        # print(self.operator_stck, self.operand_stck,len(self.operator_stck))
        cur_char = s[s_iter]
        if cur_char.isdigit():
            next_iter = s_iter+1
            while next_iter<len(s) and s[next_iter].isdigit():
                next_iter += 1
            self.operand_stck.append(int(s[s_iter: next_iter]))
            s_iter = next_iter-1
        elif cur_char != ' ':
            if cur_char == '+' or cur_char == '-':
                while self.operator_stck:
                    perform_operation()
            elif self.operator_stck and (self.operator_stck[-1]=="*" or self.operator_stck[-1]=="/"):
                perform_operation()
            self.operator_stck.append(cur_char)
        s_iter+=1
    while self.operator_stck:
        perform_operation()
    return self.operand_stck[-1]

'''
    91. PROBLEM DESCRIPTION (https://leetcode.com/problems/search-a-2d-matrix-ii/)
'''
def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
    m, n = len(matrix), len(matrix[0])
    row_idx, col_idx = 0, n-1
    while row_idx<m and col_idx>-1:
        cur_num = matrix[row_idx][col_idx]
        if cur_num == target:
            return True
        elif cur_num > target:
            col_idx-=1
        else:
            row_idx+=1
    return False

'''
    92. PROBLEM DESCRIPTION (https://leetcode.com/problems/delete-node-in-a-linked-list/)
'''
def deleteNode(self, node):
    """
    :type node: ListNode
    :rtype: void Do not return anything, modify node in-place instead.
    """
    node.val = node.next.val
    node.next = node.next.next

'''
    93. PROBLEM DESCRIPTION (https://leetcode.com/problems/course-schedule/)
'''
def canFinish(self, numCourses: int, prerequisites: list[list[int]]) -> bool:
    myqueue, inedges , adj_list = [], [0]*numCourses , defaultdict(list)
    for p in prerequisites:
        adj_list[p[1]].append(p[0])
        inedges[p[0]]+=1
    for course_num in range(numCourses):
        if inedges[course_num]==0:
            myqueue.append(course_num)
    num_vertices_visited = 0
    while myqueue:
        popped_vertex = myqueue.pop()
        num_vertices_visited+=1
        for adj_v in adj_list[popped_vertex]:
            inedges[adj_v]-=1
            if inedges[adj_v] == 0:
                myqueue.append(adj_v)
    return numCourses == num_vertices_visited

'''
    94. PROBLEM DESCRIPTION (https://leetcode.com/problems/surrounded-regions/)
'''
def solve(self, board: list[list[str]]) -> None:
    """
    Do not return anything, modify board in-place instead.
    """
    m, n = len(board), len(board[0])        
    def fill_region(board, row, col):
        if row<m and col<n and row>-1 and col>-1 and board[row][col] == 'O':
            board[row][col] = 'Y'
            fill_region(board, row, col+1)
            fill_region(board, row, col-1)
            fill_region(board, row+1, col)
            fill_region(board, row-1, col)
    
    def convert_board(board):
        for i in range(m):
            for j in range(n):
                cur_val = board[i][j]
                if cur_val == 'O':
                    board[i][j] = 'X'
                elif cur_val == 'Y':
                    board[i][j] = 'O'

    for i in range(0, m):
        fill_region(board, i, 0)
        fill_region(board, i, n-1)
    for i in range(1, n-1):
        fill_region(board, 0, i)
        fill_region(board, m-1, i)
    convert_board(board)

'''
    95. PROBLEM DESCRIPTION (https://leetcode.com/problems/number-of-1-bits/)
'''
def hammingWeight(self, n: int) -> int:
    result = 0
    while n>0:
        n = n & (n-1)
        result+=1
    return result

'''
    96. PROBLEM DESCRIPTION (https://leetcode.com/problems/excel-sheet-column-number/)
'''
def titleToNumber(self, columnTitle: str) -> int:
    result, n = 0, len(columnTitle)
    for i in range(n):
        result = result*26 + (ord(columnTitle[i])-ord('A')+1)
    return result

'''
    97. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximum-product-subarray/)
'''
def maxProduct(self, nums: list[int]) -> int:
    max_positive, min_negative, result = 1, 1, nums[0]
    for x in nums:
        temp_max = max(x, max(max_positive*x, min_negative*x))
        min_negative = min(x, min(min_negative*x, max_positive*x))
        max_positive = temp_max
        result = max(result, max_positive)
    return result

'''
    98. PROBLEM DESCRIPTION (https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/)
'''
def sortedArrayToBST(self, nums: list[int]) -> TreeNode | None:
        
    def helper(nums, lb, ub):
        if lb>ub:
            return None
        mid = (lb+ub)//2
        root = TreeNode(nums[mid])
        root.right = helper(nums, mid+1, ub)
        root.left = helper(nums, lb, mid-1)
        return root

    return helper(nums, 0, len(nums)-1)

'''
    99. PROBLEM DESCRIPTION (https://leetcode.com/problems/middle-of-the-linked-list/)
'''
def middleNode(self, head: ListNode | None) -> ListNode | None:
    slow, fast = head, head
    while fast and fast.next:
        slow = slow.next
        fast = fast.next.next
    return slow

'''
    100. PROBLEM DESCRIPTION (https://leetcode.com/problems/move-zeroes/)
'''
def moveZeroes(self, nums: list[int]) -> None:
    """
    Do not return anything, modify nums in-place instead.
    """
    non_zero_index = 0
    for index in range(len(nums)):
        if nums[index] != 0:
            nums[non_zero_index]= nums[index]
            non_zero_index+=1

    nums[non_zero_index:len(nums)]= [0]*(len(nums)-non_zero_index)

'''
    101. PROBLEM DESCRIPTION (https://leetcode.com/problems/contiguous-array/)
'''
def findMaxLength(self, nums: List[int]) -> int:
    mydict, cur_count, result = {0:-1}, 0, 0
    for idx, x in enumerate(nums):
        cur_count += (1 if x==1 else -1)
        if cur_count in mydict:
            result = max(result, idx - mydict[cur_count])
        else:
            mydict[cur_count] = idx
    return result

'''
    102. PROBLEM DESCRIPTION (https://leetcode.com/problems/n-queens/)
'''
def solveNQueens(self, n: int) -> list[list[str]]:
    self.result, self.queen_pos, self.col_placed_set, self.diag1_placed_set, self.diag2_placed_set = [], [], set(), set(), set()
    self.board = [['.']*n for _ in range(n)]
    
    def isValidCell(row, col):
        if col in self.col_placed_set or col+row in self.diag1_placed_set or col-row in self.diag2_placed_set:
            return False
        return True

    def helper(row):
        if row == n:
            copy = self.board[:]
            sol = []
            for c in copy:
                sol.append("".join(c[:]))
            self.result.append(sol)
            return
        for col_cand in range(n):
            if isValidCell(row, col_cand):
                self.col_placed_set.add(col_cand)
                self.diag1_placed_set.add(col_cand+row)
                self.diag2_placed_set.add(col_cand-row)
                self.board[row][col_cand] = 'Q'
                helper(row+1)
                self.col_placed_set.remove(col_cand)
                self.diag1_placed_set.remove(col_cand+row)
                self.diag2_placed_set.remove(col_cand-row)
                self.board[row][col_cand] = '.'

    helper(0)
    return self.result

'''
    103. PROBLEM DESCRIPTION (https://leetcode.com/problems/backspace-string-compare/)
'''
def backspaceCompare(self, s: str, t: str) -> bool:
    index1, index2 = len(s)-1, len(t)-1
    
    def get_next_character_index(string, index):
        num_backspaces = 0
        while index>-1:
            if index>-1 and string[index]=='#':
                num_backspaces+=1
            elif num_backspaces>0:
                num_backspaces-=1
            else:
                break
            index-=1
        return index
    count =0
    while index1>-1 or index2>1:
        index1 = get_next_character_index(s, index1)
        index2 = get_next_character_index(t, index2)
        if index1<0 or index2<0:
            return index1==index2
        if s[index1] != t[index2]:
            return False
        index1-=1
        index2-=1
    return True

'''
    104. PROBLEM DESCRIPTION (https://leetcode.com/problems/last-stone-weight/)
'''
def lastStoneWeight(self, stones: list[int]) -> int:
    mymap, max_stone = defaultdict(int), stones[0]
    for x in stones:
        mymap[x]+=1
        max_stone = max(max_stone, x)
    index = max_stone
    while index>=1:
        if mymap[index]%2==1:
            prev_stone = index-1
            while prev_stone>=1 and mymap[prev_stone]==0:
                prev_stone-=1
            if prev_stone<1:
                return index
            mymap[index-prev_stone]+=1
            mymap[prev_stone]-=1
            index = max(prev_stone, index-prev_stone)
        else:
            index-=1
    return 0

def lastStoneWeight(self, stones: list[int]) -> int:
    heapq.heapify_max(stones)
    while len(stones)>1:
        current_largest = heapq.heappop_max(stones)
        current_second_largest = heapq.heappop_max(stones)
        if current_largest != current_second_largest:
            heapq.heappush_max(stones, current_largest - current_second_largest) 
    return stones[-1] if stones else 0

'''
    105. PROBLEM DESCRIPTION (http://leetcode.com/problems/convert-bst-to-greater-tree/)
'''
def convertBST(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
    self.sum_til_now = 0
    def helper(root):
        if not root:
            return
        helper(root.right)
        root.val += self.sum_til_now
        self.sum_til_now = root.val
        helper(root.left)
    helper(root)
    return root

'''
    106. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-depth-of-binary-tree/)
'''
def minDepth(self, root: TreeNode | None) -> int:
    if not root:
        return 0
    if not root.left:
        return 1+self.minDepth(root.right)
    elif not root.right:
        return 1+self.minDepth(root.left)
    return 1+min(self.minDepth(root.left), self.minDepth(root.right))

'''
    107. PROBLEM DESCRIPTION (https://leetcode.com/problems/reorder-list/)
'''
def reorderList(self, head: ListNode | None) -> None:
    """
    Do not return anything, modify head in-place instead.
    """
    slow, fast = head, head
    while (fast and fast.next):
        slow = slow.next
        fast = fast.next.next
    prev, curr = None, slow
    while curr:
        curr.next, prev, curr = prev, curr, curr.next
    while (prev.next):
        head.next, head = prev, head.next
        prev.next, prev = head, prev.next

'''
    108. PROBLEM DESCRIPTION (https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/)
'''
def bstFromPreorder(self, preorder: list[int]) -> TreeNode | None:
    n = len(preorder)
    def helper(index, ub):
        if index>ub:
            return None
        cur_num = preorder[index]
        root = TreeNode(cur_num)
        inflection_point = index+1
        while inflection_point<=ub and preorder[inflection_point]<cur_num:
            inflection_point+=1
        root.left = helper(index+1, inflection_point-1)
        root.right = helper(inflection_point, ub)
        return root

    return helper(0, n-1)

'''
    109. PROBLEM DESCRIPTION (https://leetcode.com/problems/is-subsequence/)
'''
def isSubsequence(self, s: str, t: str) -> bool:
    s_index, t_index, s_len, t_len = 0, 0, len(s), len(t) 
    while s_index<s_len and t_index<t_len:
        if s[s_index]==t[t_index]:
            s_index+=1
        t_index+=1
    return s_index == s_len

'''
    110. PROBLEM DESCRIPTION (https://leetcode.com/problems/detect-capital/)
'''
def detectCapitalUse(self, word: str) -> bool:
    if len(word) ==1:
        return True
    firstCapital, secondCapital = 'A' <= word[0] <= 'Z', 'A' <= word[1] <= 'Z'
    allLower = not firstCapital or not secondCapital
    allHigher = firstCapital and secondCapital
    for c in word[1:]:
        if allLower and (c<'a' or c>'z'):
            return False
        if allHigher and (c<'A' or c>'Z'):
            return False
    return True

'''
    111. PROBLEM DESCRIPTION (https://leetcode.com/problems/sort-list/)
'''
def sortList(self, head: ListNode | None) -> ListNode | None:
    if not head or not head.next:
        return head
    slow, fast = head, head.next
    while fast and fast.next:
        slow, fast = slow.next, fast.next.next
    fast = slow.next
    slow.next = None
    head1 = self.sortList(head)
    head2 = self.sortList(fast)
    return self.mergehelper(head1, head2)

def mergehelper(self, head1, head2):
    dummyhead = ListNode(0)
    node_iter = dummyhead
    while head1 and head2:
        if head1.val<head2.val:
            node_iter.next = head1
            head1 = head1.next
        else:
            node_iter.next = head2
            head2 = head2.next
        node_iter = node_iter.next
    if head1:
        node_iter.next = head1
    else:
        node_iter.next = head2
    return dummyhead.next

'''
    112. PROBLEM DESCRIPTION (https://leetcode.com/problems/pascals-triangle/)
'''
def generate(self, numRows: int) -> list[list[int]]:
    result = [[1]]
    for i in range(2, numRows+1):
        prev_row, new_row_result = result[-1], [1]
        for col_idx in range(0, (i+1)//2-1):
            new_row_result.append(prev_row[col_idx]+ prev_row[col_idx+1])
        if i%2==0:
            new_row_result = new_row_result + new_row_result[::-1]
        else:
            new_row_result = new_row_result + new_row_result[-2::-1]
        result.append(new_row_result)
    return result

'''
    113. PROBLEM DESCRIPTION (https://leetcode.com/problems/house-robber-ii/)
'''
def rob(self, nums: list[int]) -> int:
    n = len(nums)
    if n==1:
        return nums[0]

    def helper(nums, lb, ub):
        prev_sum, cur_sum = 0, 0
        for x in nums[lb:ub]:
            prev_sum, cur_sum = cur_sum, max(prev_sum+x, cur_sum)
        return cur_sum

    return max(helper(nums, 0, n-1), helper(nums, 1, n))

'''
    114. PROBLEM DESCRIPTION (https://leetcode.com/problems/flipping-an-image/)
'''
def flipAndInvertImage(self, image: list[list[int]]) -> list[list[int]]:
    n = len(image)
    for row in range(n):
        for col in range(0,n//2):
            image[row][col], image[row][n-1-col] = 1 - image[row][n-1-col], 1 - image[row][col]
        if n%2==1:
            image[row][n//2]=1-image[row][n//2]
    return image

'''
    115. PROBLEM DESCRIPTION (https://leetcode.com/problems/lexicographical-numbers/)
'''
def lexicalOrder(self, n: int) -> list[int]:
    cur_num, result = 1, []
    for _ in range(n):
        result.append(cur_num)
        if cur_num * 10 <= n:
            cur_num*=10
        else:
            while cur_num%10==9 or cur_num==n:
                cur_num //= 10
            cur_num+=1
    return result

'''
    116. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximal-square/)
'''
def maximalSquare(self, matrix: list[list[str]]) -> int:
    result, m, n = 0, len(matrix), len(matrix[0])
    dp_prev = [0]*n
    for i in range(m):
        dp_next = [0]*n
        dp_next[0] = 1 if matrix[i][0]=='1' else 0
        for j in range(1,n):
            if matrix[i][j] == '1':
                dp_next[j] = 1 + min([dp_next[j-1], dp_prev[j-1], dp_prev[j]])
        dp_prev = dp_next
        result = max(result, max(dp_next))
    return result*result

def maximalSquare(self, matrix: list[list[str]]) -> int:
    result, m, n = 0, len(matrix), len(matrix[0])
    height, stck = [0]*(n+1), []
    for i in range(m):
        stck = []
        for j in range(n+1):
            cur_num = matrix[i][j] if j<n else 0
            if cur_num == '1':
                height[j]+=1
            else:
                height[j] = 0
            while stck and height[j]<=height[stck[-1]]:
                popped_index = stck.pop()
                width = j-1-(stck[-1] if stck else -1)
                result = max(result, min(width, height[popped_index]))
            stck.append(j)
    return result*result
    
'''
    117. PROBLEM DESCRIPTION (https://leetcode.com/problems/jewels-and-stones/)
'''
def numJewelsInStones(self, jewels: str, stones: str) -> int:
    jewelset, result = set(jewels), 0
    for x in stones:
        if x in jewelset:
            result +=1
    return result

'''
    118. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/)
'''
def findMinArrowShots(self, points: list[list[int]]) -> int:
    points.sort(key = lambda x: x[0])
    cur_reach, result = points[0][1], 1
    for p in points:
        if p[0]>cur_reach:
            result += 1
            cur_reach = p[1]
        else:
            cur_reach = min(cur_reach, p[1])

    return result

'''
    119. PROBLEM DESCRIPTION (https://leetcode.com/problems/132-pattern/)
'''
def find132pattern(self, nums: list[int]) -> bool:
    mystck = []
    second = None
    for x in reversed(nums):
        if second and x<second:
            return True
        while mystck and x>mystck[-1]:
            second = mystck.pop()
        mystck.append(x)
    return False

'''
    120. PROBLEM DESCRIPTION (https://leetcode.com/problems/lemonade-change/)
'''
def lemonadeChange(self, bills: list[int]) -> bool:
    num_5, num_10 = 0, 0
    for x in bills:
        if x == 5:
            num_5+=1
        elif x == 10:
            num_10+=1
            num_5-=1
        else:
            if num_10 > 0:
                num_10-=1
                num_5-=1
            else: 
                num_5-=3
        if num_5<0:
            return False
    return True

'''
    121. PROBLEM DESCRIPTION (https://leetcode.com/problems/valid-parenthesis-string/)
'''
def checkValidString(self, s: str) -> bool:
    max_open, min_open = 0, 0
    for x in s:
        if x=='(':
            max_open+=1
            min_open+=1
        elif x==')':
            max_open-=1
            min_open-=1
        else:
            max_open+=1
            min_open-=1
        if max_open<0:
            return False
        min_open = max(min_open, 0)
    return min_open==0

'''
    122. PROBLEM DESCRIPTION (https://leetcode.com/problems/arranging-coins/)
'''
def arrangeCoins(self, n: int) -> int:
    lb, ub = 1, n//2+1
    while lb<=ub:
        mid = (lb+ub)//2
        total = mid*(mid+1)//2
        if total<=n:
            lb = mid+1
        else:
            ub = mid-1
    return ub

'''
    123. PROBLEM DESCRIPTION (https://leetcode.com/problems/minesweeper/)
'''
def updateBoard(self, board: List[List[str]], click: List[int]) -> List[List[str]]:
    self.m, self.n, self.board, self.dir = len(board), len(board[0]), board, [[0,1],[0,-1], [1,1], [1,-1], [1,0], [-1,0], [-1,1], [-1,-1]]
    if board[click[0]][click[1]] == 'M':
        board[click[0]][click[1]] = 'X'
        return board

    def get_adjacent_count(row, col):
        total_count =0
        for d in self.dir:
            new_row, new_col = row+d[0], col+d[1]
            if new_row>-1 and new_col>-1 and new_row<self.m and new_col<self.n and self.board[new_row][new_col]=='M':
                total_count+=1
        return total_count

    def revealsquare(row, col):
        count_zeros = get_adjacent_count(row, col)
        if count_zeros ==0:
            self.board[row][col] = 'B'
            for d in self.dir:
                new_row, new_col = row+d[0], col+d[1]
                if new_row>-1 and new_col>-1 and new_row<self.m and new_col<self.n and self.board[new_row][new_col]=='E':
                    revealsquare(new_row, new_col)
        else:
            self.board[row][col] = str(count_zeros)
    revealsquare(click[0], click[1])
    return board

'''
    124. PROBLEM DESCRIPTION (https://leetcode.com/problems/valid-perfect-square/)
'''
def isPerfectSquare(self, num: int) -> bool:
    lb, ub = 1, num//2
    while lb<ub:
        mid = (lb+ub)//2
        if mid*mid>=num:
            ub = mid
        else:
            lb = mid+1
    return lb*lb==num

'''
    125. PROBLEM DESCRIPTION (https://leetcode.com/problems/n-queens-ii/)
'''
def totalNQueens(self, n: int) -> int:
    self.n, col, diag1, diag2 = n, 0, 0, 0
    
    def solve(row, col, diag1, diag2):
        if row==self.n:
            return 1
        total_count = 0
        for iter_col in range(0, self.n):
            col_bit = 1<<iter_col
            diag1_bit = 1<<(row+iter_col)
            diag2_bit = 1<<(self.n-1+row-iter_col)
            if  (col & col_bit) or (diag1 & diag1_bit) or (diag2 & diag2_bit): 
                continue    
            total_count += solve(row+1, col|col_bit, diag1|diag1_bit, diag2|diag2_bit)
        return total_count

    return solve(0, col, diag1, diag2)

'''
    126. PROBLEM DESCRIPTION (https://leetcode.com/problems/remove-duplicates-from-sorted-list/)
'''
def deleteDuplicates(self, head: ListNode | None) -> ListNode | None:
    cur_node = head

    while cur_node:
        next_node = cur_node.next
        while next_node and next_node.val==cur_node.val:
            next_node = next_node.next
        cur_node.next = next_node
        cur_node = cur_node.next

    return head

'''
    127. PROBLEM DESCRIPTION (https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/)
'''
def deleteDuplicates(self, head: ListNode | None) -> ListNode | None:
    dummyhead = ListNode()
    result_iter = dummyhead
    while head:
        cur_val = head.val
        if head.next and head.next.val==cur_val:
            while head and head.val==cur_val:
                head = head.next
        else:
            result_iter.next = head
            head = head.next
            result_iter = result_iter.next
    result_iter.next = None
    return dummyhead.next

'''
    128. PROBLEM DESCRIPTION (https://leetcode.com/problems/partition-list/)
'''
def partition(self, head: ListNode | None, x: int) -> ListNode | None:
    less_than_head, more_than_head = ListNode(), ListNode()
    iter_less_than, iter_more_than = less_than_head, more_than_head
    while head:
        if head.val<x:
            iter_less_than.next = head
            iter_less_than = iter_less_than.next
        else:
            iter_more_than.next = head
            iter_more_than = iter_more_than.next
        head = head.next
    iter_less_than.next = more_than_head.next
    iter_more_than.next = None
    return less_than_head.next

'''
    129. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximal-rectangle/)
'''
def maximalRectangle(self, matrix: list[list[str]]) -> int:
    m, n, result = len(matrix), len(matrix[0]), 0
    height = [0]*(n+1)
    for i in range(m):
        stck = []
        for j in range(n+1):
            cur_val = '0' if j==n else matrix[i][j]
            if cur_val == '1':
                height[j]+=1
            else:
                height[j]=0
            while stck and height[j]<=height[stck[-1]]:
                popped_idx = stck.pop()
                cur_len = j - 1 -(stck[-1] if stck else -1)
                result = max(result, cur_len*height[popped_idx])
            stck.append(j)
    return result

'''
    130. PROBLEM DESCRIPTION (https://leetcode.com/problems/reverse-linked-list-ii/)
'''
def reverseBetween(self, head: ListNode | None, left: int, right: int) -> ListNode | None:
    dummyhead = ListNode()
    dummyhead.next, head = head, dummyhead 
    self.last_node, self.next_node = None, None
    for i in range(left-1):
        head = head.next

    def reverse_helper(head, num_nodes):
        if num_nodes == 0:
            self.prev_node = head
            self.next_node = head.next if head else None
            return head
        next_reversed_node = reverse_helper(head.next, num_nodes-1)
        self.prev_node.next = head
        self.prev_node = head
        return next_reversed_node

    head.next = reverse_helper(head.next, right-left)
    self.prev_node.next = self.next_node
    return dummyhead.next

'''
    131. PROBLEM DESCRIPTION (https://leetcode.com/problems/array-partition/)
'''
def arrayPairSum(self, nums: List[int]) -> int:
    total = 0
    nums.sort()
    for i in range(0, len(nums), 2):
        total+=nums[i]
    return total

'''
    132. PROBLEM DESCRIPTION (https://leetcode.com/problems/super-ugly-number/)
'''
def nthSuperUglyNumber(self, n: int, primes: list[int]) -> int:
    result, pq, num_elements = [1], [0]*len(primes), 1
    for p in primes:
        pq.append((1, p, 1))
    heapq.heapify(pq)
    while num_elements < n:
        popped_product, popped_prime, popped_prime_count = heapq.heappop(pq)

        if popped_product != result[-1]:
            result.append(popped_product)
            num_elements +=1
        heapq.heappush(pq, (popped_prime*result[popped_prime_count-1], popped_prime, popped_prime_count+1))
    return result[-1]

'''
    133. PROBLEM DESCRIPTION (https://leetcode.com/problems/image-smoother/)
'''
def imageSmoother(self, img: list[list[int]]) -> list[list[int]]:
    m, n, dir = len(img), len(img[0]), [[1,0],[1,-1],[1,1],[-1,0],[-1,-1],[-1,1],[0,1],[0,-1]]
    result = [[0]*n for _ in range(m)]
    
    def average_helper(row, col):
        cur_total, neighbor_count = img[row][col], 1
        for d in dir:
            new_row, new_col = d[0]+row, d[1]+col
            if new_row>-1 and new_row<m and new_col<n and new_col>-1:
                cur_total += img[new_row][new_col]
                neighbor_count +=1
        return cur_total//neighbor_count

    
    for i in range(m):
        for j in range(n):
            result[i][j] = average_helper(i, j)
    return result

'''
    134. PROBLEM DESCRIPTION (https://leetcode.com/problems/binary-tree-tilt/)
'''
def findTilt(self, root: Optional[TreeNode]) -> int:
    self.tilt = 0
    def tilt_helper(root) -> int: #(tilt, sum)
        if not root:
            return 0
        leftsum, rightsum = tilt_helper(root.left), tilt_helper(root.right)
        self.tilt += abs(leftsum-rightsum)
        return leftsum+rightsum+root.val
    tilt_helper(root)
    return self.tilt
    
'''
    135. PROBLEM DESCRIPTION (https://leetcode.com/problems/distribute-candies/)
'''
def distributeCandies(self, candyType: list[int]) -> int:
    return min(len(set(candyType)), len(candyType)//2)

'''
    136. PROBLEM DESCRIPTION (https://leetcode.com/problems/trapping-rain-water/)
'''
def trap(self, height: list[int]) -> int:
    n, stck, total_water = len(height), [], 0
    for i in range(n):
        cur_height = height[i]
        while stck and cur_height>=height[stck[-1]]:
            popped_idx = stck.pop()
            if stck:
                cur_len, cur_water_height = i - stck[-1]-1, min(cur_height, height[stck[-1]]) - height[popped_idx]
                total_water += cur_len*cur_water_height
        stck.append(i)
    return total_water

'''
    137. PROBLEM DESCRIPTION (https://leetcode.com/problems/first-unique-character-in-a-string/)
'''
def firstUniqChar(self, s: str) -> int:
    mymap = defaultdict(int)
    for c in s:
        mymap[c]+=1
    for idx, c in enumerate(s):
        if mymap[c]==1:
            return idx
    return -1

'''
    138. PROBLEM DESCRIPTION (https://leetcode.com/problems/perfect-squares/)
'''
def numSquares(self, n: int) -> int:
    dp = [0]*(n+1)
    dp[0] = 0
    for idx in range(1, n+1):
        dp[idx] = idx
        for perfect_square in range(1, math.isqrt(idx)+1):
            cur_square = perfect_square*perfect_square
            dp[idx]=min(dp[idx], 1+dp[idx-cur_square])
    return dp[n]

'''
    139. PROBLEM DESCRIPTION (https://leetcode.com/problems/path-sum/)
'''
def hasPathSum(self, root: TreeNode | None, targetSum: int) -> bool:
    if not root:
        return False
    cur_num = targetSum-root.val
    if cur_num==0 and not root.left and not root.right:
        return True
    return self.hasPathSum(root.left, cur_num) | self.hasPathSum(root.right, cur_num)

'''
    140. PROBLEM DESCRIPTION (https://leetcode.com/problems/merge-k-sorted-lists/)
'''
def mergeKLists(self, lists: list[ListNode | None]) -> ListNode | None:
        
    def mergelists(left, right)->ListNode:
        dummynode = ListNode()
        head = dummynode
        while left and right:
            if left.val <= right.val:
                dummynode.next = left
                left = left.next
            else:
                dummynode.next = right
                right = right.next
            dummynode = dummynode.next
        dummynode.next = left if left else right
        return head.next

    def mergelisthelper(lists, lb, ub) -> ListNode:
        if lb==ub:
            return lists[lb]
        mid = (lb+ub)//2
        leftmerged = mergelisthelper(lists, lb, mid)
        rightmerged = mergelisthelper(lists, mid+1, ub)

        return mergelists(leftmerged, rightmerged)

    if not lists:
        return None
    return mergelisthelper(lists, 0, len(lists)-1)

'''
    141. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-increasing-path-in-a-matrix/)
'''
def longestIncreasingPath(self, matrix: list[list[int]]) -> int:
    m, n, answer, directions = len(matrix), len(matrix[0]), 0, [[0,1],[0,-1],[-1,0],[1,0]]
    self.memo = [[0]*n for _ in range(m)]
    
    def helper(row, col):
        if self.memo[row][col]>0:
            return self.memo[row][col]
        cur_num, cur_max_path = matrix[row][col], 0
        for d in directions:
            new_row, new_col = d[0]+row, d[1]+col
            if new_row>-1 and new_row<m and new_col>-1 and new_col<n and matrix[new_row][new_col]>cur_num:
                cur_max_path = max(cur_max_path, helper(new_row, new_col))
        self.memo[row][col] = 1+cur_max_path
        return self.memo[row][col]
    
    for i in range(m):
        for j in range(n):
            answer = max(answer, helper(i, j))
    return answer

'''
    142. PROBLEM DESCRIPTION (https://leetcode.com/problems/intersection-of-two-arrays-ii/)
'''
def intersect(self, nums1: list[int], nums2: list[int]) -> list[int]:
    mymap, answer = defaultdict(int), []
    for x in nums1:
        mymap[x]+=1
    for x in nums2:
        if mymap[x]:
            answer.append(x)
            mymap[x]-=1
    return answer

'''
    143. PROBLEM DESCRIPTION (https://leetcode.com/problems/reverse-string/)
'''
def reverseString(self, s: list[str]) -> None:
    """
    Do not return anything, modify s in-place instead.
    """
    l = len(s)
    for i in range(l//2):
        s[i], s[l-i-1] = s[l-i-1], s[i]

'''
    144. PROBLEM DESCRIPTION (https://leetcode.com/problems/merge-intervals/)
'''
def merge(self, intervals: list[list[int]]) -> list[list[int]]:
    intervals.sort(key=lambda x: x[0])
    current_end, result, current_start = intervals[0][1], [], intervals[0][0] 
    for interval in intervals[1:]:
        if current_end<interval[0]:
            result.append([current_start, current_end])
            current_start, current_end = interval[0], interval[1]
        else:
            current_end = max(current_end, interval[1])
    result.append([current_start, current_end])
    return result

'''
    145. PROBLEM DESCRIPTION (https://leetcode.com/problems/median-of-two-sorted-arrays/)
'''
def findMedianSortedArrays(self, nums1: list[int], nums2: list[int]) -> float:
    len1, len2 = len(nums1), len(nums2)
    if len1>len2:
        return self.findMedianSortedArrays(nums2,nums1)
    lb, ub = 0, 2*len1
    while lb<=ub:
        mid1 = (lb+ub)//2
        mid2 = len1+len2-mid1
        L1 = float(-inf) if mid1==0 else nums1[(mid1-1)//2]
        L2 = float(-inf) if mid2==0 else nums2[(mid2-1)//2]
        R1 = float(inf) if mid1==2*len1 else nums1[mid1//2]
        R2 = float(inf) if mid2==2*len2 else nums2[mid2//2]
        if L1>R2:
            ub = mid1-1
        elif L2>R1:
            lb = mid1+1
        else:
            return (min(R1,R2)+max(L1, L2))/2
    return -1

'''
    146. PROBLEM DESCRIPTION (https://leetcode.com/problems/excel-sheet-column-title/)
'''
def convertToTitle(self, columnNumber: int) -> str:
    result = ''
    while columnNumber>0:
        result = chr(ord('A')+(columnNumber-1)%26) + result
        columnNumber = (columnNumber-1)//26
    return result

'''
    147. PROBLEM DESCRIPTION (https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)
'''
def twoSum(self, numbers: list[int], target: int) -> list[int]:
    left, right = 0, len(numbers)-1
    while left<right:
        cur_sum = numbers[left]+numbers[right]
        if cur_sum < target:
            left+=1
        elif cur_sum > target:
            right-=1
        else:
            return [left+1, right+1]
    return []

'''
    148. PROBLEM DESCRIPTION (https://leetcode.com/problems/zigzag-conversion/)
'''
def convert(self, s: str, numRows: int) -> str:
    if numRows == 1:
        return s
    row_strings, n = ["" for _ in range(numRows)], len(s)
    for step in range(numRows):
        iterator_index = step
        while iterator_index < n:
            prev_index, iterator_index = iterator_index, iterator_index + 2*numRows -2
            row_strings[step] += s[prev_index]
            if step == 0 or step == numRows-1:
                continue
            if prev_index +2*(numRows -step) -2<n:
                row_strings[step] += s[prev_index +2*(numRows -step) -2]
    return "".join(row_strings)

'''
    149. PROBLEM DESCRIPTION (https://leetcode.com/problems/sum-root-to-leaf-numbers/)
'''
def sumNumbers(self, root: TreeNode | None) -> int:
    def helper(root, val):
        if not root:
            return 0
        cur_sum = val*10 + root.val
        if not root.left and not root.right:
            return cur_sum
        return helper(root.left, cur_sum) + helper(root.right, cur_sum)
    return helper(root, 0)

'''
    150. PROBLEM DESCRIPTION (https://leetcode.com/problems/burst-balloons/)
'''
def maxCoins(self, nums: list[int]) -> int:
    extended_nums, n = [1]+nums+[1], len(nums)
    dp = [[0]*(n+2) for _ in range(n+3)]
    for size in range(2, n+2):
        for left in range(n-size+2):
            right = left+size
            for k in range(left+1, right):
                cur_prod = extended_nums[left]*extended_nums[k]*extended_nums[right]
                dp[left][right] = max(dp[left][right], cur_prod+dp[left][k]+dp[k][right])
    return dp[0][n+1]

'''
    151. PROBLEM DESCRIPTION (https://leetcode.com/problems/isomorphic-strings/)
'''
def isIsomorphic(self, s: str, t: str) -> bool:
    mapping_dict, reverse_set, n = {}, set(), len(s)
    for i in range(n):
        cur_s, cur_t = s[i], t[i]
        if cur_s in mapping_dict:
            if mapping_dict[cur_s]!=cur_t:
                return False
        else:
            if cur_t in reverse_set:
                return False
            reverse_set.add(cur_t)
            mapping_dict[cur_s] = cur_t
    return True

'''
    152. PROBLEM DESCRIPTION (https://leetcode.com/problems/ugly-number/)
'''
def isUgly(self, n: int) -> bool:
    if n==0:
        return False
    cur_prime_list = [2,3,5]
    for cur_prime in cur_prime_list:
        while n%cur_prime == 0:
            n //= cur_prime
    return n == 1

'''
    153. PROBLEM DESCRIPTION (https://leetcode.com/problems/restore-ip-addresses/)
'''
def restoreIpAddresses(self, s: str) -> list[str]:
    n, self.result, self.parts = len(s), [], []
    def helper(current_index):
        num_parts = len(self.parts)
        if num_parts == 4:
            if n > current_index:
                return
            self.result.append(".".join(self.parts))
            return
        cur_num =0
        for iter_len in range(3):
            if current_index+iter_len>=n:
                return
            cur_num = cur_num*10 + int(s[current_index+iter_len])
            if cur_num>=0 and cur_num<=255:
                self.parts.append(s[current_index:current_index+iter_len+1])
                helper(current_index+iter_len+1)
                self.parts.pop()
            if iter_len == 0 and cur_num==0:
                return
    
    helper(0)
    return self.result

'''
    154. PROBLEM DESCRIPTION (https://leetcode.com/problems/triangle/)
'''
def minimumTotal(self, triangle: list[list[int]]) -> int:
    triangle_size, dp_prev = len(triangle), triangle[-1]
    for row_offset in range(1, triangle_size):
        dp_cur = [0]*(triangle_size-row_offset)
        for i in range(triangle_size-row_offset):
            dp_cur[i] = triangle[triangle_size-row_offset-1][i] + min(dp_prev[i], dp_prev[i+1])
        dp_prev = dp_cur
    return dp_prev[0]

'''
    155. PROBLEM DESCRIPTION (https://leetcode.com/problems/binary-tree-paths/)
'''
def binaryTreePaths(self, root: TreeNode | None) -> list[str]:
    self.result = []
    def helper(root, cur_str):
        if not root:
            return
        cur_str_val= str(root.val)
        cur_str += cur_str_val
        if not root.left and not root.right:
            self.result.append(cur_str)
            return
        cur_str+="->"
        helper(root.left, cur_str)
        helper(root.right, cur_str)
    helper(root, "")
    return self.result

'''
    156. PROBLEM DESCRIPTION (https://leetcode.com/problems/count-of-smaller-numbers-after-self/)
'''
def countSmaller(self, nums: list[int]) -> list[int]:
    n = len(nums)
    self.index_arr, self.result = [idx for idx in range(n)] , [0]*n
    
    def update_counts(left, right, mid):
        left_ptr, right_ptr = left, mid+1
        sorted_index_list = []
        while left_ptr<=mid and right_ptr<=right:
            cur_left, cur_right = nums[self.index_arr[left_ptr]], nums[self.index_arr[right_ptr]]
            if cur_left<=cur_right:
                self.result[self.index_arr[left_ptr]]+=(right_ptr-mid-1)
                sorted_index_list.append(self.index_arr[left_ptr])
                left_ptr+=1
            else:
                sorted_index_list.append(self.index_arr[right_ptr])
                right_ptr+=1
        while left_ptr<=mid:
            self.result[self.index_arr[left_ptr]]+=(right_ptr-mid-1)
            sorted_index_list.append(self.index_arr[left_ptr])
            left_ptr+=1
        while right_ptr<=right:
            sorted_index_list.append(self.index_arr[right_ptr])
            right_ptr+=1
        self.index_arr[left: right+1] = sorted_index_list 

    def divide_conquer_helper(left, right):
        if left>=right:
            return
        mid = (left+right)//2
        divide_conquer_helper(left, mid)
        divide_conquer_helper(mid+1, right)
        update_counts(left, right, mid)
    
    divide_conquer_helper(0, n-1)
    return self.result

'''
    157. PROBLEM DESCRIPTION (https://leetcode.com/problems/intersection-of-two-arrays/)
'''
def intersection(self, nums1: list[int], nums2: list[int]) -> list[int]:
    set1, result = set(nums1), []
    for x in nums2:
        if x in set1:
            set1.remove(x)
            result.append(x)
    return result

'''
    158. PROBLEM DESCRIPTION (https://leetcode.com/problems/the-skyline-problem/)
'''
def getSkyline(self, buildings: list[list[int]]) -> list[list[int]]:
    n = len(buildings)

    def mergeskylines(leftskyline, rightskyline):
        current_height, left_idx, right_idx, final_result, leftprevheight, rightprevheight = -1, 0, 0, [], 0, 0
        while left_idx < len(leftskyline) and right_idx < len(rightskyline):
            cur_left_building, cur_right_building = leftskyline[left_idx], rightskyline[right_idx]
            x_index = None
            if cur_left_building[0]<cur_right_building[0]:
                leftprevheight = cur_left_building[1]
                x_index = cur_left_building[0]
                left_idx+=1
            elif cur_right_building[0]<cur_left_building[0]:
                rightprevheight = cur_right_building[1]
                x_index = cur_right_building[0]
                right_idx+=1
            else:
                leftprevheight, rightprevheight = cur_left_building[1], cur_right_building[1]
                x_index = cur_left_building[0]
                left_idx+=1
                right_idx+=1
            
            new_height = max(leftprevheight, rightprevheight)
            
            if new_height != current_height:
                final_result.append([x_index, new_height])
                current_height = new_height
        
        while left_idx < len(leftskyline):
            if current_height!=leftskyline[left_idx][1]:
                current_height=leftskyline[left_idx][1]
                final_result.append([leftskyline[left_idx][0], current_height])
            left_idx+=1
        while right_idx < len(rightskyline):
            if current_height!=rightskyline[right_idx][1]:
                current_height = rightskyline[right_idx][1]
                final_result.append([rightskyline[right_idx][0], current_height])
            right_idx+=1
        return final_result

    def mergehelper(left, right):
        if left>right:
            return []
        if left == right:
            return [[buildings[left][0], buildings[left][2]], [buildings[left][1], 0]]
        mid = (left+right)//2
        leftskyline = mergehelper(left, mid)
        rightskyline = mergehelper(mid+1, right)
        return mergeskylines(leftskyline, rightskyline)

    return mergehelper(0, n-1)

'''
    159. PROBLEM DESCRIPTION (http://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/)
'''
def lowestCommonAncestor(self, root: 'TreeNode', p: 'TreeNode', q: 'TreeNode') -> 'TreeNode':
    if not root or root==p or root==q:
        return root
    left, right = self.lowestCommonAncestor(root.left, p, q), self.lowestCommonAncestor(root.right, p, q)
    if left and right:
        return root
    return left if left else right

'''
    160. PROBLEM DESCRIPTION (https://leetcode.com/problems/h-index/)
'''
def hIndex(self, citations: list[int]) -> int:
    citations.sort()
    n = len(citations)
    for idx in range(n):
        cur_documents = n-idx
        if cur_documents<=citations[idx]:
            return cur_documents
    return 0

'''
    161. PROBLEM DESCRIPTION (https://leetcode.com/problems/sum-of-left-leaves/)
'''
def sumOfLeftLeaves(self, root: TreeNode | None) -> int:
    if not root:
        return 0
    total = 0
    if root.left and not root.left.left and not root.left.right:
        total+=root.left.val
    return total + self.sumOfLeftLeaves(root.left) + self.sumOfLeftLeaves(root.right)

'''
    162. PROBLEM DESCRIPTION (https://leetcode.com/problems/ransom-note/)
'''
def canConstruct(self, ransomNote: str, magazine: str) -> bool:
    magazine_map = defaultdict(int)
    for c in magazine:
        magazine_map[c] += 1
    for c in ransomNote:
        if magazine_map[c]==0:
            return False
        magazine_map[c]-=1
    return True

'''
    163. PROBLEM DESCRIPTION (https://leetcode.com/problems/reconstruct-itinerary/)
'''
def findItinerary(self, tickets: list[list[str]]) -> list[str]:
    self.flight_map, sorted_tickets, self.result = defaultdict(list), tickets.sort(), []
    for ticket in tickets[::-1]:
        self.flight_map[ticket[0]].append(ticket[1])
    
    def visit_helper(src):
        cur_dest_list = self.flight_map[src]
        while cur_dest_list:
            visit_helper(cur_dest_list.pop())
        self.result.append(src)

    visit_helper("JFK")
    return self.result[::-1]

'''
    164. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-number-of-refueling-stops/)
'''
def minRefuelStops(self, target: int, startFuel: int, stations: list[list[int]]) -> int:
    current_fuel, current_x, fuel_heap, num_refuel = startFuel, 0, [], 0
    for station in stations:
        current_fuel -= (station[0]-current_x)
        while fuel_heap and current_fuel<0:
            num_refuel+=1
            current_fuel -= heapq.heappop(fuel_heap)
        if current_fuel<0:
            return -1
        current_x = station[0]
        heapq.heappush(fuel_heap, -station[1])
    while fuel_heap and current_fuel< target-current_x:
        num_refuel += 1
        current_fuel -= heapq.heappop(fuel_heap)
    return num_refuel if current_fuel >= target-current_x else -1

'''
    165. PROBLEM DESCRIPTION (https://leetcode.com/problems/largest-rectangle-in-histogram/)
'''
def largestRectangleArea(self, heights: list[int]) -> int:
    stck, result, n = [], 0, len(heights)
    for idx in range(n+1):
        cur_height = heights[idx] if idx<n else 0
        while stck and cur_height<=heights[stck[-1]]:
            popped_idx = stck.pop()
            x_length = idx - (stck[-1]+1 if stck else 0)
            result = max(result, x_length*heights[popped_idx])
        stck.append(idx)
    return result

'''
    166. PROBLEM DESCRIPTION (https://leetcode.com/problems/count-complete-tree-nodes/)
'''
def countNodes(self, root: TreeNode | None) -> int:

    def heighthelper(root):
        if not root:
            return 0
        return 1+heighthelper(root.left)

    if not root:
        return 0
    leftheight, rightheight = heighthelper(root.left), heighthelper(root.right)
    if leftheight==rightheight:
        return 2**leftheight + self.countNodes(root.right)
    else:
        return 2**rightheight + self.countNodes(root.left)

'''
    167. PROBLEM DESCRIPTION (https://leetcode.com/problems/sliding-window-maximum/)
'''
def maxSlidingWindow(self, nums: list[int], k: int) -> list[int]:
    n, q, result = len(nums), deque(), []
    for i in range(n):
        cutoff_index, cur_num = i-k, nums[i]
        if q and cutoff_index>=q[0]:
            q.popleft()
        while q and nums[q[-1]]<=cur_num:
            q.pop()
        q.append(i)
        if i-k+1 < 0:
            continue
        result.append(nums[q[0]])
    return result

'''
    168. PROBLEM DESCRIPTION (https://leetcode.com/problems/summary-ranges/)
'''
def summaryRanges(self, nums: list[int]) -> list[str]:
    n, idx, result = len(nums), 0, []
    while idx < n:
        start_idx, end_idx = idx, idx+1
        cur_str = str(nums[start_idx])
        while end_idx < n and nums[end_idx]==nums[end_idx-1]+1:
            end_idx+=1
        if start_idx < end_idx-1:
            cur_str += "->"+str(nums[end_idx-1])
        result.append(cur_str)
        idx = end_idx
    return result

'''
    169. PROBLEM DESCRIPTION (https://leetcode.com/problems/first-missing-positive/)
'''
def firstMissingPositive(self, nums: list[int]) -> int:
    idx, n = 0, len(nums)
    while idx<n:
        correct_placement_idx = nums[idx]-1
        if 0<=correct_placement_idx<n and nums[idx]!=nums[correct_placement_idx]:
            nums[idx], nums[correct_placement_idx] = nums[correct_placement_idx], nums[idx]
        else:
            idx+=1
    for idx, num in enumerate(nums):
        if num != idx+1:
            return idx+1
    return n+1

'''
    170. PROBLEM DESCRIPTION (https://leetcode.com/problems/binary-tree-maximum-path-sum/)
'''
def maxPathSum(self, root: TreeNode | None) -> int:
    self.max_path = root.val
    
    def helper(root):
        if not root:
            return 0
        left_max_path, right_max_path = max(0, helper(root.left)), max(0, helper(root.right))
        self.max_path = max(self.max_path, left_max_path+right_max_path+root.val)
        return max(root.val, root.val+max(left_max_path, right_max_path))
    
    helper(root)
    return self.max_path
    
'''
    171. PROBLEM DESCRIPTION (https://leetcode.com/problems/decode-string/)
'''
def decodeString(self, s: str) -> str:
    value_stck, string_stck, cur_num, cur_str = len(s), [], [], 0, ""
    for c in s:
        if '0'<=c<='9':
            cur_num = cur_num*10 +int(c)
        elif 'a'<=c<='z':
            cur_str += c
        elif c == '[':
            value_stck.append(cur_num)
            cur_num = 0
            string_stck.append(cur_str)
            cur_str=""
        else:
            repeat_count = value_stck.pop()
            prev_string = string_stck.pop()
            for i in range(repeat_count):
                prev_string += cur_str
            cur_str = prev_string
    return cur_str

'''
    172. PROBLEM DESCRIPTION (https://leetcode.com/problems/missing-number/)
'''
def missingNumber(self, nums: list[int]) -> int:
    n = len(nums)
    abs_sum, cur_sum = n*(n+1)//2, sum(nums)
    return abs_sum - cur_sum 

'''
    173. PROBLEM DESCRIPTION (https://leetcode.com/problems/kth-smallest-element-in-a-bst/)
'''
def kthSmallest(self, root: TreeNode | None, k: int) -> int:
    stck = []
    while stck or root:
        while root:
            stck.append(root)
            root=root.left
        popped_node = stck.pop()
        k-=1
        if k == 0:
            return popped_node.val
        root = popped_node.right
    return -1

'''
    174. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-increasing-subsequence/)
'''
def lengthOfLIS(self, nums: list[int]) -> int:
    stck = []

    def binarysearch_helper(num):
        lb, ub = 0, len(stck)
        while lb<ub:
            mid = (lb+ub)//2
            if stck[mid]<num:
                lb = mid+1
            else:
                ub = mid
        return lb
    
    for x in nums:
        insert_index = binarysearch_helper(x)
        if insert_index == len(stck):
            stck.append(x)
        else:
            stck[insert_index]=x
    return len(stck)

'''
    175. PROBLEM DESCRIPTION (https://leetcode.com/problems/coin-change/)
'''
def coinChange(self, coins: list[int], amount: int) -> int:
    dp = [amount+1]*(amount+1)
    dp[0] = 0
    for i in range(1, amount+1):
        for c in coins:
            index = i-c
            if index<0:
                continue
            dp[i] = min(dp[i], dp[index]+1)
    return -1 if dp[amount]==(amount+1) else dp[amount]

'''
    176. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-distance-between-bst-nodes/)
'''
def minDiffInBST(self, root: TreeNode | None) -> int:
    stck, prev_node, result = [], None, None
    while stck or root:
        while root:
            stck.append(root)
            root=root.left
        popped_ele = stck.pop()
        if prev_node:
            cur_diff = popped_ele.val -  prev_node.val
            if not result or cur_diff<result:
                result = cur_diff
        prev_node = popped_ele
        root = popped_ele.right
    return result

'''
    177. PROBLEM DESCRIPTION (https://leetcode.com/problems/spiral-matrix/)
'''
def spiralOrder(self, matrix: list[list[int]]) -> list[int]:
    m, n, step_count, result = len(matrix), len(matrix[0]), 0, []
    while len(result)<m*n:
        for col_idx in range(step_count, n-step_count):
            result.append(matrix[step_count][col_idx])
        for row_idx in range(step_count+1, m-step_count):
            result.append(matrix[row_idx][n-step_count-1])
        if step_count != m-1-step_count:
            for col_idx in range(n-step_count-2, step_count-1, -1):
                result.append(matrix[m-1-step_count][col_idx])
        if step_count != n-step_count-1:
            for row_idx in range(m-2-step_count, step_count, -1):
                result.append(matrix[row_idx][step_count])
        step_count+=1
    return result

'''
    178. PROBLEM DESCRIPTION (https://leetcode.com/problems/word-ladder/)
'''
def ladderLength(self, beginWord: str, endWord: str, wordList: list[str]) -> int:
    q, wordset, max_len = deque([(beginWord, 1)]), set(wordList), len(wordList)
    
    def append_candidates_to_list(popped_word, seq_len, q, wordset):
        char_iter, word_len = 'a', len(popped_word)
        for str_idx in range(word_len):
            for char_iter in ascii_lowercase:
                new_candidate_str = popped_word[:str_idx]+char_iter+popped_word[str_idx+1:]
                if new_candidate_str in wordset:
                    wordset.remove(new_candidate_str)
                    q.append((new_candidate_str, seq_len))
    
    while q:
        popped_word, popped_seq_len = q.popleft()
        if popped_word == endWord:
            return popped_seq_len
        append_candidates_to_list(popped_word, popped_seq_len+1, q, wordset)
    return 0

'''
    179. PROBLEM DESCRIPTION (https://leetcode.com/problems/contains-duplicate-ii/)
'''
def containsNearbyDuplicate(self, nums: list[int], k: int) -> bool:
    mydict = {}
    for idx, x in enumerate(nums):
        if x in mydict:
            if idx - mydict[x]<=k:
                return True
        mydict[x] = idx
    return False

'''
    180. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-consecutive-sequence/)
'''
def longestConsecutive(self, nums: list[int]) -> int:
    if not nums:
        return 0
    myset, result = set(nums), 0
    for x in myset:
        if x-1 not in myset:
            cur_len=0
            while x in myset:
                x+=1
                cur_len+=1
            result = max(result, cur_len)
    return result

'''
    181. PROBLEM DESCRIPTION (https://leetcode.com/problems/regular-expression-matching/)
'''
def isMatch(self, s: str, p: str) -> bool:
    s_len, p_len = len(s), len(p)
    dp = [[False]*(p_len+1) for _ in range(s_len+1)]
    dp[s_len][p_len] = True
    for s_idx in range(s_len, -1, -1):
        for p_idx in range(p_len-1, -1, -1):
            is_match = False
            if s_idx < s_len:
                is_match = s[s_idx] == p[p_idx] or p[p_idx]=='.'
            if p_idx+1<p_len and p[p_idx+1]=='*':
                dp[s_idx][p_idx] =  (dp[s_idx][p_idx+2] if p_idx+2<=p_len else False) or (is_match and dp[s_idx+1][p_idx])
            else:
                dp[s_idx][p_idx] = is_match and dp[s_idx+1][p_idx+1]
    return dp[0][0]

'''
    182. PROBLEM DESCRIPTION (https://leetcode.com/problems/unique-email-addresses/)
'''
def numUniqueEmails(self, emails: list[str]) -> int:
    email_set = set()
    for email in emails:
        address_split = email.split("@")
        local_end = address_split[0].find('+')
        if local_end!=-1:
            address_split[0] = address_split[0][:local_end]
        address_split[0] = re.sub(r"\.", "", address_split[0])
        reconstructed_email_id = "@".join(address_split)
        email_set.add(reconstructed_email_id)
    return len(email_set)

'''
    183. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-window-substring/)
'''
def minWindow(self, s: str, t: str) -> str:
    s_len, idx_q, map_t, map_s = len(s), deque(), defaultdict(int), defaultdict(int)
    result_idx, result, start_idx, end_idx = [-1,-1], s_len+1, 0, 0
    for c in t:
        map_t[c]+=1
    count_total = len(map_t)
    while end_idx<s_len:
        cur_c = s[end_idx]
        if cur_c in map_t:
            map_s[cur_c]+=1
            idx_q.append(end_idx)
            if map_s[cur_c]==map_t[cur_c]:
                count_total-=1
        if count_total==0:
            while count_total==0:
                if result>end_idx-idx_q[0]+1:
                    result = end_idx-idx_q[0]+1
                    result_idx = [idx_q[0], end_idx]
                map_s[s[idx_q[0]]]-=1
                if map_s[s[idx_q[0]]]==map_t[s[idx_q[0]]]-1:
                    count_total+=1
                idx_q.popleft()
        end_idx+=1
    return s[result_idx[0]:result_idx[1]+1] if result !=s_len+1 else ""

'''
    184. PROBLEM DESCRIPTION (https://leetcode.com/problems/power-of-three/)
'''
def isPowerOfThree(self, n: int) -> bool:
    if n==0:
        return False
    if n==1:
        return True
    return n%3==0 and self.isPowerOfThree(n//3)

'''
    185. PROBLEM DESCRIPTION (https://leetcode.com/problems/top-k-frequent-elements/)
'''
def topKFrequent(self, nums: list[int], k: int) -> list[int]:
    freq_map, result, result_idx, n = Counter(nums), [], 0, len(nums)
    count_buckets = [[] for _ in range(n)]
    for x in freq_map.keys():
        count_buckets[freq_map[x]-1].append(x)
    for bucket_idx in range(n-1, -1, -1):
        cur_bucket = count_buckets[bucket_idx]
        for cur_num in cur_bucket:
            result.append(cur_num)
            result_idx+=1
            if result_idx==k:
                return result
    return result

def topKFrequent(self, nums: list[int], k: int) -> list[int]:
    freq_map, n = Counter(nums), len(nums)
    freq_keys_list = list(freq_map.keys())

    def partitionhelper(left, right, freq_keys_list):
        pivot_idx, pivot_freq = left, freq_map[freq_keys_list[left]]
        left += 1
        while left<=right:
            if pivot_freq<=freq_map[freq_keys_list[left]]:
                left += 1
            elif pivot_freq>freq_map[freq_keys_list[right]]:
                right -=1
            else:
                freq_keys_list[left], freq_keys_list[right] = freq_keys_list[right], freq_keys_list[left]
                left, right = left+1, right-1
        freq_keys_list[right], freq_keys_list[pivot_idx] = freq_keys_list[pivot_idx], freq_keys_list[right]
        return right

    left, right = 0, len(freq_keys_list)-1
    while left<right:
        cur_partition = partitionhelper(left, right, freq_keys_list)
        if cur_partition < k:
            left = cur_partition+1
        else:
            right = cur_partition-1
    return freq_keys_list[:k]

'''
    186. PROBLEM DESCRIPTION (https://leetcode.com/problems/next-permutation/)
'''
def nextPermutation(self, nums: list[int]) -> None:
    """
    Do not return anything, modify nums in-place instead.
    """
    n = len(nums)
    index = n-2
    while index>-1:
        if nums[index]<nums[index+1]:
            break
        index-=1
    if index == -1:
        nums.sort()
        return
    index_right = index+1
    while index_right<n and nums[index_right]>nums[index]:
        index_right +=1
    index_right -= 1
    nums[index] , nums[index_right] = nums[index_right], nums[index]
    nums[index+1:] = sorted(nums[index+1:])

'''
    187. PROBLEM DESCRIPTION (https://leetcode.com/problems/search-in-rotated-sorted-array/)
'''
def search(self, nums: list[int], target: int) -> int:
    n = len(nums)
    lb, ub = 0, n-1
    while lb < ub:
        mid = (lb+ub)//2
        if nums[mid] < nums[ub]:
            ub = mid
        else:
            lb = mid+1
    start_index, end_index = lb, lb+n-1
    while start_index < end_index:
        mid = (start_index+end_index)//2
        if nums[mid%n] < target:
            start_index = mid+1
        else:
            end_index = mid
    return start_index%n if nums[start_index%n]==target else -1

'''
    188. PROBLEM DESCRIPTION (https://leetcode.com/problems/unique-paths-ii/)
'''
def uniquePathsWithObstacles(self, obstacleGrid: list[list[int]]) -> int:
    m, n = len(obstacleGrid), len(obstacleGrid[0])
    if obstacleGrid[0][0]==1:
        return 0
    dp = [1]+[0]*(n-1)
    for row_idx in range(0, m):
        dp[0] = 0 if obstacleGrid[row_idx][0]==1 else dp[0]
        for col_idx in range(1, n):
            dp[col_idx] = (dp[col_idx]+dp[col_idx-1] if obstacleGrid[row_idx][col_idx]==0 else 0)
    return dp[n-1]

'''
    189. PROBLEM DESCRIPTION (https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/)
'''
def zigzagLevelOrder(self, root: TreeNode | None) -> list[list[int]]:
    myq, result, islefttoright = deque(), [], 1
    if not root:
        return result
    myq.append(root)
    while myq:
        num_nodes = len(myq)
        result_line = []
        for _ in range(num_nodes):
            popped_ele = myq.popleft()
            result_line.append(popped_ele.val)
            if popped_ele.left:
                myq.append(popped_ele.left)
            if popped_ele.right:
                myq.append(popped_ele.right)
        if not islefttoright:
            result_line.reverse()
        result.append(result_line)
        islefttoright = 1 - islefttoright
    return result

'''
    190. PROBLEM DESCRIPTION (https://leetcode.com/problems/island-perimeter/)
'''
def islandPerimeter(self, grid: list[list[int]]) -> int:
    vertical_lines, horizontal_lines, m, n = 0, 0, len(grid), len(grid[0])
    for row_idx in range(m):
        for col_idx in range(n):
            if grid[row_idx][col_idx]==1:
                vertical_lines+=2
                horizontal_lines+=2
                if row_idx>0 and grid[row_idx-1][col_idx]==1:
                    horizontal_lines-=2
                if col_idx>0 and grid[row_idx][col_idx-1]==1:
                    vertical_lines-=2
    return horizontal_lines+vertical_lines

'''
    191. PROBLEM DESCRIPTION (https://leetcode.com/problems/word-break/)
'''
def wordBreak(self, s: str, wordDict: list[str]) -> bool:
    class TrieNode:
        def __init__(self):
            self.isWord = False
            self.children = {}

        def add(self, word):
            cur_node = self
            for c in word:
                if c not in cur_node.children:
                    cur_node.children[c] = TrieNode()
                cur_node = cur_node.children[c]
            cur_node.isWord = True
    
    root, s_len = TrieNode(), len(s)
    for word in wordDict:
        root.add(word)
    dp = [True] + [False]*s_len
    for i in range(s_len):
        if dp[i]:
            cur_node = root
            for j in range(i, s_len):
                cur_c = s[j]
                if cur_c not in cur_node.children:
                    break
                cur_node = cur_node.children[cur_c]
                if cur_node.isWord:
                    dp[j+1] = True
    return dp[s_len]

'''
    192. PROBLEM DESCRIPTION (https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/)
'''
def findMin(self, nums: list[int]) -> int:
    left, right = 0, len(nums)-1
    while left<right:
        mid = (left+right)//2
        if nums[mid]<nums[right]:
            right = mid
        else:
            left = mid+1
    return nums[left]

'''
    193. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-size-subarray-sum/)
'''
def minSubArrayLen(self, target: int, nums: list[int]) -> int:
    n, start_idx, sliding_sum = len(nums), 0, 0
    result = n+1
    for i in range(n):
        sliding_sum += nums[i]
        while sliding_sum >= target:
            result = min(result, i-start_idx+1)
            sliding_sum -= nums[start_idx]
            start_idx+=1
    return 0 if result==n+1 else result

'''
    194. PROBLEM DESCRIPTION (https://leetcode.com/problems/find-k-pairs-with-smallest-sums/)
'''
def kSmallestPairs(self, nums1: list[int], nums2: list[int], k: int) -> list[list[int]]:
    len1, len2 = len(nums1), len(nums2)
    myheap, result = [], []
    for idx in range(min(k,len1)):
        myheap.append((nums1[idx]+nums2[0], idx, 0))
    heapq.heapify(myheap)
    for _ in range(k):
        _, popped_idx1, popped_idx2 = heapq.heappop(myheap)
        result.append([nums1[popped_idx1], nums2[popped_idx2]])
        if popped_idx2+1 < len2:
            heapq.heappush(myheap, (nums1[popped_idx1]+nums2[popped_idx2+1], popped_idx1, popped_idx2+1))
    return result

'''
    195. PROBLEM DESCRIPTION (https://leetcode.com/problems/max-area-of-island/)
'''
def maxAreaOfIsland(self, grid: list[list[int]]) -> int:
    m, n, result, self.grid, directions = len(grid), len(grid[0]), 0, grid, [[0,1],[1,0],[-1,0],[0,-1]]
    
    def helper(row :int, col :int)->int:
        current_count = 0
        if row<0 or col<0 or row>=m or col>=n or self.grid[row][col]==0:
            return current_count
        self.grid[row][col]=0
        for d in directions:
            current_count += helper(row+d[0], col+d[1])
        return current_count+1

    for i in range(m):
        for j in range(n):
            result = max(result, helper(i, j))
    return result

'''
    196. PROBLEM DESCRIPTION (https://leetcode.com/problems/kth-largest-element-in-a-stream/)
'''
def __init__(self, k: int, nums: list[int]):
    self.myheap, self.k = [], k
    for x in nums:
        self.add(x)

def add(self, val: int) -> int:
    heapq.heappush(self.myheap, val)
    if len(self.myheap)>self.k:
        heapq.heappop(self.myheap)
    return self.myheap[0]

'''
    197. PROBLEM DESCRIPTION (https://leetcode.com/problems/k-th-symbol-in-grammar/)
'''
def kthGrammar(self, n: int, k: int) -> int:
    if n==1:
        return 0
    if k%2==0:
        return 1-self.kthGrammar(n-1, k//2)
    return self.kthGrammar(n-1, (k+1)//2)

'''
    198. PROBLEM DESCRIPTION (https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/)
'''
def shipWithinDays(self, weights: list[int], days: int) -> int:
    lb, ub = max(weights), sum(weights)
    def get_num_days(capacity: int)->int:
        num_days_elapsed, cur_weight = 0, 0
        for w in weights:
            if w+cur_weight>capacity:
                num_days_elapsed +=1
                cur_weight = w
            else:
                cur_weight += w
        return num_days_elapsed+1
    
    while lb<ub:
        mid = (lb+ub)//2
        if get_num_days(mid) <= days:
            ub = mid
        else:
            lb = mid+1
    return lb

'''
    199. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximum-level-sum-of-a-binary-tree/)
'''
def maxLevelSum(self, root: TreeNode | None) -> int:
    dq, max_sum, max_level, cur_level = deque([root]), root.val, 1, 1
    while dq:
        num_nodes_in_level, current_level_sum = len(dq), 0
        for _ in range(num_nodes_in_level):
            popped_node = dq.popleft()
            current_level_sum += popped_node.val
            if popped_node.left:
                dq.append(popped_node.left)
            if popped_node.right:
                dq.append(popped_node.right)
        if current_level_sum > max_sum:
            max_sum = current_level_sum
            max_level = cur_level
        cur_level+=1
    return max_level

'''
    200. PROBLEM DESCRIPTION (https://leetcode.com/problems/shortest-unsorted-continuous-subarray/)
'''
def findUnsortedSubarray(self, nums: list[int]) -> int:
    min_misplaced_num, max_misplaced_num, n = None, None, len(nums)
    for idx, x in enumerate(nums):
        if idx>0 and nums[idx-1]>x:
            if min_misplaced_num is None or min_misplaced_num>=x:
                min_misplaced_num = x
            if max_misplaced_num is None or max_misplaced_num<nums[idx-1]:
                max_misplaced_num = nums[idx-1]
    if min_misplaced_num is None:
        return 0
    placement_min_idx, placement_max_idx = 0 , n-1
    while placement_min_idx<n and nums[placement_min_idx]<=min_misplaced_num :
        placement_min_idx+=1
    while placement_max_idx>=0 and nums[placement_max_idx]>=max_misplaced_num:
        placement_max_idx-=1
    return placement_max_idx - placement_min_idx + 1

'''
    201. PROBLEM DESCRIPTION (https://leetcode.com/problems/check-if-array-pairs-are-divisible-by-k/)
'''
def canArrange(self, arr: list[int], k: int) -> bool:
    modbucket = [0]*k
    for x in arr:
        modbucket[x%k]+=1
    if modbucket[0]%2!=0:
        return False
    for i in range(1, (k+1)//2):
        if modbucket[i]!= modbucket[k-i]:
            return False
    if k%2==0 and modbucket[k//2]%2!=0:
        return False
    return True

'''
    202. PROBLEM DESCRIPTION (https://leetcode.com/problems/edit-distance/)
'''
def minDistance(self, word1: str, word2: str) -> int:
    word1_len, word2_len = len(word1), len(word2)
    dp = [[idx]+[0]*(word2_len) for idx in range(word1_len+1)]
    dp[0] = [i for i in range(word2_len+1)]
    for word1_idx in range(1, word1_len+1):
        for word2_idx in range(1, word2_len+1):
            isMatch = 0 if word1[word1_idx-1] == word2[word2_idx-1] else 1
            dp[word1_idx][word2_idx] = min(dp[word1_idx-1][word2_idx-1]+isMatch , min(dp[word1_idx][word2_idx-1], dp[word1_idx-1][word2_idx])+1)
    return dp[word1_len][word2_len]

'''
    203. PROBLEM DESCRIPTION (https://leetcode.com/problems/path-sum-ii/)
'''
def pathSum(self, root: TreeNode | None, targetSum: int) -> list[list[int]]:
    self.cur_path, self.result = [], []
    def helper(root, targetSum):
        if not root:
            return
        self.cur_path.append(root.val)
        targetSum-=root.val
        if not root.left and not root.right and targetSum==0:
            self.result.append(self.cur_path[:])
        helper(root.left, targetSum)
        helper(root.right, targetSum)
        self.cur_path.pop()
    helper(root, targetSum)
    return self.result

'''
    204. PROBLEM DESCRIPTION (https://leetcode.com/problems/partition-equal-subset-sum/)
'''
def canPartition(self, nums: list[int]) -> bool:
        nums_sum, n = sum(nums), len(nums)
        self.memo = [[None]*(nums_sum//2+1) for _ in range(n)]
        
        def helper(index, cur_sum):
            # print(index, cur_sum)
            if index>=n:
                if cur_sum==0:
                    return True
                return False
            if self.memo[index][cur_sum] is not None:
                return self.memo[index][cur_sum]
            if cur_sum >= nums[index]:
                self.memo[index][cur_sum] = helper(index+1, cur_sum) or helper(index+1, cur_sum-nums[index])
                return self.memo[index][cur_sum]
            self.memo[index][cur_sum] = False
            return False
        
        if nums_sum%2!=0:
            return False
        return helper(0, nums_sum//2)

'''
    205. PROBLEM DESCRIPTION (https://leetcode.com/problems/path-sum-iii/)
'''
def pathSum(self, root: TreeNode | None, targetSum: int) -> int:
    self.map = defaultdict(int)
    self.map[0]=1
    
    def helper(root, cur_sum):
        if not root:
            return 0
        cur_sum += root.val
        cur_paths = self.map[cur_sum-targetSum]
        self.map[cur_sum]+=1
        cur_paths += helper(root.left, cur_sum) + helper(root.right, cur_sum)
        self.map[cur_sum]-=1
        return cur_paths

    return helper(root, 0) 

'''
    206. PROBLEM DESCRIPTION (https://leetcode.com/problems/palindromic-substrings/)
'''
def countSubstrings(self, s: str) -> int:
    self.result, n = 0, len(s)
    def expand_from_center(left, right):
        while left>=0 and right<n:
            if s[left]!=s[right]:
                break
            left-=1
            right+=1
            self.result+=1
    for idx in range(n-1):
        expand_from_center(idx, idx)
        expand_from_center(idx, idx+1)
    expand_from_center(n-1,n-1)
    return self.result

'''
    207. PROBLEM DESCRIPTION (https://leetcode.com/problems/remove-boxes/)
'''
def removeBoxes(self, boxes: list[int]) -> int:
    n = len(boxes)+1
    self.memo = [[[None]*n for _ in range(n)] for _ in range(n)]
    
    def helper(left, right, k):
        if left>right:
            return 0
        while right>left and boxes[right-1]==boxes[right]:
            right-=1
            k+=1
        if self.memo[left][right][k] is not None:
            return self.memo[left][right][k]
        self.memo[left][right][k] = helper(left, right-1, 0) + (k+1)*(k+1)
        for idx in range(left, right):
            if boxes[idx]==boxes[right]:
                self.memo[left][right][k] = max(self.memo[left][right][k], helper(left, idx, k+1)+ helper(idx+1, right-1, 0))
        return self.memo[left][right][k]
    
    return helper(0, n-2, 0)

'''
    208. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-palindrome/)
'''
def longestPalindrome(self, s: str) -> int:
    result, char_map, oddexists = 0, defaultdict(int), False
    for c in s:
        char_map[c]+=1
    charkeyset = list(char_map.keys())
    for k in charkeyset:
        cur_count = char_map[k]
        oddexists = oddexists or (cur_count%2==1)
        result += (cur_count//2)*2
    return result + (1 if oddexists else 0 )

'''
    209. PROBLEM DESCRIPTION (https://leetcode.com/problems/reverse-vowels-of-a-string/)
'''
def reverseVowels(self, s: str) -> str:
    vowels, cArr, left, right = set("aeiouAEIOU"), [c for c in s], 0, len(s)-1
    while left < right:
        if cArr[left] not in vowels:
            left+=1
        elif cArr[right] not in vowels:
            right-=1
        else:
            cArr[left], cArr[right] = cArr[right], cArr[left]
            left, right = left+1, right-1
    return "".join(cArr)

'''
    210. PROBLEM DESCRIPTION (https://leetcode.com/problems/spiral-matrix-ii/)
'''
def generateMatrix(self, n: int) -> list[list[int]]:
    matrix, cur_num, spiral_depth = [[0]*n for _ in range(n)], 1, 0
    while cur_num<=n*n:
        for col_iter in range(spiral_depth, n-spiral_depth):
            matrix[spiral_depth][col_iter] = cur_num
            cur_num+=1
        
        for row_iter in range(spiral_depth+1, n-spiral_depth):
            matrix[row_iter][n-spiral_depth-1] = cur_num
            cur_num +=1
        
        for col_iter in range(n-spiral_depth-2, spiral_depth-1, -1):
            matrix[n-spiral_depth-1][col_iter] = cur_num
            cur_num += 1
        
        for row_iter in range(n-2-spiral_depth, spiral_depth, -1):
            matrix[row_iter][spiral_depth] = cur_num
            cur_num += 1
        spiral_depth += 1
    return matrix

'''
    211. PROBLEM DESCRIPTION (https://leetcode.com/problems/unique-binary-search-trees/)
'''
def numTrees(self, n: int) -> int:
    dp = [1,1]+ [0]*(n-1)
    for num_nodes in range(2, n+1):
        for num_nodes_left in range(0, num_nodes):
            dp[num_nodes] += (dp[num_nodes_left]*dp[num_nodes-num_nodes_left-1])
    return dp[n]

'''
    212. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-harmonious-subsequence/)
'''
def findLHS(self, nums: list[int]) -> int:
    num_dict, result = defaultdict(int), 0
    for x in nums:
        num_dict[x] +=1
    keyset = list(num_dict.keys())
    for key in keyset:
        if key+1 in num_dict:
            result = max(result, num_dict[key]+num_dict[key+1])
    return result

'''
    213. PROBLEM DESCRIPTION (https://leetcode.com/problems/subtree-of-another-tree/)
'''
def isSubtree(self, root: TreeNode | None, subRoot: TreeNode | None) -> bool:
        
    def checkSubtree(root, subroot):
        if not root and not subroot:
            return True
        if not root or not subroot:
            return False
        if root.val != subroot.val:
            return False
        return checkSubtree(root.left, subroot.left) and checkSubtree(root.right, subroot.right)
    
    if not root:
        return False
    return checkSubtree(root, subRoot) or self.isSubtree(root.left, subRoot) or self.isSubtree(root.right, subRoot)

'''
    214. PROBLEM DESCRIPTION (https://leetcode.com/problems/kth-smallest-number-in-multiplication-table/)
'''
def findKthNumber(self, m: int, n: int, k: int) -> int:
    left, right = 1, m*n
    
    def get_num_smaller_equal(cur_val):
        result = 0
        for m_val in range(m):
            result += min(n, cur_val//(m_val+1))
        return result
    
    while left<right:
        mid = (left+right)//2
        current_max_k = get_num_smaller_equal(mid)
        if current_max_k >= k:
            right = mid
        else:
            left = mid+1
    return left

'''
    215. PROBLEM DESCRIPTION (https://leetcode.com/problems/frog-jump/)
'''
def canCross(self, stones: list[int]) -> bool:
    n, stone_map = len(stones), { s:idx for idx, s in enumerate(stones)}
    self.memo = [[None]*(n+1) for _ in range(n)]
    
    def helper(stone_idx, cur_jump_distance):
        if stone_idx== n-1:
            return True
        if self.memo[stone_idx][cur_jump_distance] is not None:
            return self.memo[stone_idx][cur_jump_distance]
        isReached, next_pos = False, cur_jump_distance+stones[stone_idx]
        if next_pos in stone_map:
            for new_jump in range(cur_jump_distance-1, cur_jump_distance+2):
                if new_jump<=0:
                    continue
                isReached = isReached or helper(stone_map[next_pos], new_jump)
        self.memo[stone_idx][cur_jump_distance] = isReached
        return isReached
    
    return helper(0, 1)

'''
    216. PROBLEM DESCRIPTION (https://leetcode.com/problems/set-mismatch/)
'''
def findErrorNums(self, nums: list[int]) -> list[int]:
    myset, n, sum_list, missing_number = set(nums), len(nums), sum(nums), 0
    for i in range(1, n+1):
        if i not in myset:
            missing_number = i
            break
    expected_sum = n * (n+1)//2
    added_num = sum_list - expected_sum + missing_number
    return [added_num, missing_number]

'''
    217. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximum-product-of-word-lengths/)
'''
def maxProduct(self, words: list[str]) -> int:
    n, result = len(words), 0
    set_map = [0]*n
    for idx, w in enumerate(words):
        hashcode = 0
        for c in w:
            hashcode |= (1<<(ord(c)- ord('a')))
        set_map[idx] = hashcode
    for idx1, w1 in enumerate(words):
        cur_code1 = set_map[idx1]
        for idx2, w2 in enumerate(words):
            cur_code2 = set_map[idx2]
            if (cur_code1 & cur_code2) == 0:
                result = max(result, len(w1)* len(w2))
    return result

'''
    218. PROBLEM DESCRIPTION (https://leetcode.com/problems/shortest-distance-to-a-character/)
'''
def shortestToChar(self, s: str, c: str) -> list[int]:
    n, char_pos_list, list_idx = len(s), [], 0
    result = [n]*n
    for idx, c_iter in enumerate(s):
        if c==c_iter:
            char_pos_list.append(idx)

    for idx, c_iter in enumerate(s):
        if c==c_iter:
            list_idx+=1
            result[idx] = 0
            continue
        if list_idx<len(char_pos_list):
            result[idx] = char_pos_list[list_idx]-idx
        if list_idx>0:
            result[idx] = min(result[idx], idx-char_pos_list[list_idx-1])

    return result

'''
    219. PROBLEM DESCRIPTION (https://leetcode.com/problems/integer-break/)
'''
def integerBreak(self, n: int) -> int:
    if n<=3:
        return n-1
    cur_prod = 1
    while n>4:
        cur_prod *= 3
        n -= 3
    return n * cur_prod

'''
    220. PROBLEM DESCRIPTION (https://leetcode.com/problems/degree-of-an-array/)
'''
def findShortestSubArray(self, nums: list[int]) -> int:
    n, start_idx = len(nums), 0
    arr_map, sliding_window_map, result = Counter(nums), defaultdict(int), n
    arr_degree = max(arr_map.values())
    for end_idx, cur_num in enumerate(nums):
        sliding_window_map[cur_num]+=1
        if sliding_window_map[cur_num]==arr_degree:
            while nums[start_idx]!=cur_num:
                sliding_window_map[nums[start_idx]]-=1
                start_idx+=1
            result = min(result, end_idx-start_idx+1)
    return result

'''
    221. PROBLEM DESCRIPTION (https://leetcode.com/problems/open-the-lock/)
'''
def openLock(self, deadends: list[str], target: str) -> int:
    bfs_q, visited_set, num_turns = deque(), set(deadends), 0
    bfs_q.append("0000")
    if "0000" in visited_set:
        return -1
    while bfs_q:
        cur_level_size = len(bfs_q)
        for _ in range(cur_level_size):
            popped_str = bfs_q.popleft()
            if popped_str == target:
                return num_turns
            char_arr = [c for c in popped_str]
            for j in range(4):
                prev_c = char_arr[j]
                if prev_c == '9':
                    char_arr[j] = '0'
                else:
                    char_arr[j] = chr(ord(prev_c)+1)
                reconstructed_str = "".join(char_arr)
                if reconstructed_str not in visited_set:
                    visited_set.add(reconstructed_str)
                    bfs_q.append(reconstructed_str)
                
                if prev_c == '0':
                    char_arr[j] = '9'
                else:
                    char_arr[j] = chr(ord(prev_c)-1)
                
                reconstructed_str = "".join(char_arr)
                if reconstructed_str not in visited_set:
                    visited_set.add(reconstructed_str)
                    bfs_q.append(reconstructed_str)
                char_arr[j] = prev_c
        num_turns+=1
    return -1

'''
    222. PROBLEM DESCRIPTION (https://www.geeksforgeeks.org/minimum-number-swaps-required-sort-array/)
'''
def num_swaps_required(nums)->int:
    n, pos_map, num_swaps = len(nums), {}, 0
    visited = [False]*n
    for idx, x in enumerate(nums):
        pos_map[x] = idx
    nums.sort()
    for i in range(n):
        if visited[i] or pos_map[nums[i]] == i:
            continue
        j=i
        while not visited[j]:
            visited[j] = True
            j = pos_map[nums[j]]
            num_swaps +=1
        num_swaps -=1
    return num_swaps

'''
    223. PROBLEM DESCRIPTION (https://leetcode.com/problems/number-of-provinces/)
'''
def findCircleNum(self, isConnected: List[List[int]]) -> int:
    n = len(isConnected)
    parent, num_provinces = [i for i in range(n)], n
    def union(x, y):
        parent_x, parent_y = get_parent(x), get_parent(y)
        parent[parent_y] = parent_x


    def get_parent(x):
        if parent[x]!=x:
            parent[x] = get_parent(parent[x])
        return parent[x]
    
    for connection_city1 in range(n):
        for connection_city2 in range(connection_city1+1, n):
            if isConnected[connection_city1][connection_city2] and get_parent(connection_city1)!=get_parent(connection_city2):
                union(connection_city1, connection_city2)
                num_provinces-=1
    
    return num_provinces

'''
    224. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-number-of-taps-to-open-to-water-a-garden/)
'''
def minTaps(self, n: int, ranges: list[int]) -> int:
    dp = [0]*(n+1)
    for idx, x in enumerate(ranges):
        left = max(0, idx-x)
        right = min(n, idx+x)
        dp[left] = max(dp[left], right)

    current_end, maxend, num_taps = 0, 0, 0
    for i in range(n+1):
        if i > maxend:
            return -1
        if i>current_end:
            num_taps += 1
            current_end = maxend
        maxend = max(maxend, dp[i])
    return num_taps 

'''
    225. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-deletions-to-make-character-frequencies-unique/)
'''
def minDeletions(self, s: str) -> int:
    char_count, result = [0]*26, 0
    for c in s:
        char_count[ord(c)-ord('a')]+=1
    char_count.sort()
    for idx in range(24, -1, -1):
        if char_count[idx] == 0:
            break
        if char_count[idx]>=char_count[idx+1]:
            result += char_count[idx]- char_count[idx+1]+(0 if char_count[idx+1]==0 else 1)
            char_count[idx]=max(0, char_count[idx+1]-1)
    return result

'''
    226. PROBLEM DESCRIPTION (https://leetcode.com/problems/find-n-unique-integers-sum-up-to-zero/)
'''
def sumZero(self, n: int) -> list[int]:
    result, cur_num = [], 1
    for i in range(n//2):
        result.append(cur_num)
        result.append(-cur_num)
        cur_num+=1
    if n%2!=0:
        result.append(0)
    return result

'''
    227. PROBLEM DESCRIPTION (https://leetcode.com/problems/partition-array-into-disjoint-intervals/)
'''
def partitionDisjoint(self, nums: list[int]) -> int:
    max_encountered_list, n, cur_min_encountered, result = nums[:], len(nums), nums[-1], 0
    for i in range(1, n):
        max_encountered_list[i] = max(max_encountered_list[i], max_encountered_list[i-1])
    for i in range(n-2, -1, -1):
        if max_encountered_list[i]<=cur_min_encountered:
            result = i+1
        cur_min_encountered = min(cur_min_encountered, nums[i])
    return result

'''
    228. PROBLEM DESCRIPTION (https://leetcode.com/problems/video-stitching/)
'''
def videoStitching(self, clips: list[list[int]], time: int) -> int:
    clips.sort()
    idx, n, current_end, new_end, num_clips = 0, len(clips), 0, 0, 0
    while idx<n and current_end<time:
        num_clips+=1
        while idx<n and clips[idx][0]<=current_end:
            new_end = max(new_end, clips[idx][1])
            idx+=1
        if new_end == current_end:
            return -1
        current_end = new_end
    return num_clips if current_end >= time else -1

'''
    229. PROBLEM DESCRIPTION (https://leetcode.com/problems/koko-eating-bananas/)
'''
def minEatingSpeed(self, piles: list[int], h: int) -> int:
    def calculate_days(speed):
        num_days = 0
        for p in piles:
            num_days += p//speed + (0 if p%speed==0 else 1)
        return num_days
    
    left, right = max(1, sum(piles)//h), max(piles)
    while left<right:
        mid = (left+right)//2
        if calculate_days(mid)>h:
            left = mid+1
        else:
            right = mid
    return left

'''
    230. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-common-subsequence/)
'''
def longestCommonSubsequence(self, text1: str, text2: str) -> int:
    len1, len2 = len(text1), len(text2)
    prev_dp = [0]*(len2+1)
    for idx1 in range(len1-1, -1, -1):
        next_dp = [0]*(len2+1)
        for idx2 in range(len2-1, -1, -1):
            if text1[idx1] == text2[idx2]:
                next_dp[idx2] = 1 + prev_dp[idx2+1]
            else:
                next_dp[idx2] = max(next_dp[idx2+1], prev_dp[idx2])
        prev_dp = next_dp
    return prev_dp[0]

'''
    231. PROBLEM DESCRIPTION (https://leetcode.com/problems/unique-number-of-occurrences/)
'''
def uniqueOccurrences(self, arr: list[int]) -> bool:
    num_map, myset = Counter(arr), set()
    for _, v in num_map.items():
        if v in myset:
            return False
        myset.add(v)
    return True

'''
    232. PROBLEM DESCRIPTION (https://leetcode.com/problems/pancake-sorting/)
'''
def pancakeSort(self, arr: list[int]) -> list[int]:
    self.arr, n, result = arr, len(arr), []
    self.idx_map = [0]*n
    def flip_helper(n):
        for i in range((n+1)//2):
            self.arr[i], self.arr[n-i],  = self.arr[n-i], self.arr[i]
            self.idx_map[self.arr[i]-1], self.idx_map[self.arr[n-i]-1] = i, n-i
    for idx, x in enumerate(arr):
        self.idx_map[x-1] = idx
    for idx in range(n-1, -1, -1):
        swap_pos = self.idx_map[idx]
        if swap_pos!=idx:
            result.append(swap_pos+1)
            flip_helper(swap_pos)
            result.append(idx+1)
            flip_helper(idx)
    return result

'''
    233. PROBLEM DESCRIPTION (https://leetcode.com/problems/cheapest-flights-within-k-stops/)
'''
def findCheapestPrice(self, n: int, flights: list[list[int]], src: int, dst: int, k: int) -> int:
    bfs_q, cur_k, price_map, result, reachable_dist_arr = deque([(src,0)]), 0, {}, -1, [-1]*n
    reachable_dist_arr[src] = 0
    for src, dest, price in flights:
        if src not in price_map:
            price_map[src] = []
        price_map[src].append([dest, price])
    while cur_k<=k+1 and bfs_q:
        cur_level_size = len(bfs_q)
        for _ in range(cur_level_size):
            popped_src, current_price = bfs_q.popleft()
            if popped_src == dst:
                if result==-1 or result>current_price:
                    result = current_price
            for dest, route_price in price_map.get(popped_src, []):
                if reachable_dist_arr[dest] == -1 or reachable_dist_arr[dest]>route_price+current_price:
                    bfs_q.append((dest, route_price+current_price))
                    reachable_dist_arr[dest] = route_price+current_price
        cur_k+=1
    return result

'''
    234. PROBLEM DESCRIPTION (https://leetcode.com/problems/check-if-all-1s-are-at-least-length-k-places-away/)
'''
def kLengthApart(self, nums: list[int], k: int) -> bool:
    prev = -1
    for idx, x in enumerate(nums):
        if x == 1:
            if prev!=-1 and idx-prev-1<k:
                return False
            prev = idx
    return True

'''
    235. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/)
'''
def maxScore(self, cardPoints: list[int], k: int) -> int:
    n = len(cardPoints)
    cur_sum = sum(cardPoints[n-k:])
    result = cur_sum 
    for i in range(n-k, n):
        cur_sum += cardPoints[(i+k)%n] - cardPoints[i]
        result = max(result, cur_sum)
    return result

'''
    236. PROBLEM DESCRIPTION (https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/)
'''
def numberOfSteps(self, num: int) -> int:
    steps = 0
    while num>0:
        if num%2==0:
            steps+=1
        else:
            steps+=2
        num >>=1
    return max(0, steps-1)

'''
    237. PROBLEM DESCRIPTION (https://leetcode.com/problems/making-a-large-island/)
'''
def largestIsland(self, grid: list[list[int]]) -> int:
    current_island_number, n, island_map, directions, self.grid = 2, len(grid), {}, [(-1,0), (0,-1), (1,0), (0,1)], grid
    def paint_islands(row, col):
        self.grid[row][col], island_size = current_island_number, 1
        for d in directions:
            new_row, new_col = d[0]+row, d[1]+col
            if new_row>=0 and new_row<n and new_col>=0 and new_col<n and self.grid[new_row][new_col]==1:
                island_size += paint_islands(new_row, new_col)
        return island_size
    
    def get_connected_island_size(row, col):
        current_island_size , visited = 1, set()
        for d in directions:
            new_row, new_col = d[0]+row, d[1]+col
            if new_row>=0 and new_row<n and new_col>=0 and new_col<n:
                cur_num = self.grid[new_row][new_col]
                if cur_num not in visited:
                    current_island_size += island_map.get(cur_num, 0)
                    visited.add(cur_num)
        return current_island_size

    for i in range(n):
        for j in range(n):
            if self.grid[i][j] == 1:
                island_size = paint_islands(i, j)
                island_map[current_island_number] = island_size
                current_island_number += 1
        
    result = max(island_map.values(), default=0)
    for i in range(n):
        for j in range(n):
            if self.grid[i][j]==0:
                result = max(result, get_connected_island_size(i , j))

    return result

'''
    238. PROBLEM DESCRIPTION (https://leetcode.com/problems/range-sum-of-bst/)
'''
def rangeSumBST(self, root: TreeNode | None, low: int, high: int) -> int:
    if not root:
        return 0
    if root.val < low:
        return self.rangeSumBST(root.right, low, high)
    if root.val > high:
        return self.rangeSumBST(root.left, low, high)
    return self.rangeSumBST(root.left, low, high) + self.rangeSumBST(root.right, low, high) + root.val

'''
    239. PROBLEM DESCRIPTION (https://leetcode.com/problems/prison-cells-after-n-days/)
'''
def prisonAfterNDays(self, cells: list[int], n: int) -> list[int]:
    state_dict, state_list = {}, []
    def get_next_state(cells):
        new_cells = cells[:]
        new_cells[0] = new_cells[-1] = 0
        for i in range(1, 7):
            new_cells[i] = 1 if cells[i-1] == cells[i+1] else 0
        return new_cells
    
    def get_hashcode(cells):
        key = 0
        for b in cells:
            key = (key << 1) | b
        return key

    state_dict[get_hashcode(cells)] = 0
    state_list.append(get_hashcode(cells))
    for idx in range(1, n+1):
        next_cell_state = get_next_state(cells)
        next_cell_hashcode = get_hashcode(next_cell_state)
        if next_cell_hashcode in state_dict:
            prev_idx = state_dict[next_cell_hashcode]
            cycle_len = idx-prev_idx
            remainder = (n-prev_idx)%cycle_len
            bitcode = state_list[remainder+prev_idx]
            return [(bitcode >> i) & 1 for i in range(7, -1, -1)]
        state_dict[next_cell_hashcode] = idx
        state_list.append(next_cell_hashcode)
        cells = next_cell_state
    return cells

'''
    240. PROBLEM DESCRIPTION (https://leetcode.com/problems/baseball-game/)
'''
def calPoints(self, operations: list[str]) -> int:
    mydq = deque()
    for op in operations:
        if op == "+":
            mydq.append(mydq[-1]+mydq[-2])
        elif op == "C":
            mydq.pop()
        elif op == "D":
            mydq.append(mydq[-1]*2)
        else:
            mydq.append(int(op))
    return sum(mydq)

'''
    241. PROBLEM DESCRIPTION (https://leetcode.com/problems/reorganize-string/)
'''
def reorganizeString(self, s: str) -> str:
    char_dict, majority, n = defaultdict(int), (len(s)+1)//2, len(s)
    for c in s:
        char_dict[c]+=1
    char_dict = dict(sorted(char_dict.items(), key=lambda item: item[1], reverse=True))
    result, result_idx = ['' for _ in range(n)], 0
    for c, val in char_dict.items():
        if val > majority:
            return ""
        for count_iter in range(val):
            if result_idx >= n:
                result_idx = 1
            result[result_idx] = c
            result_idx+=2
    return "".join(result)

'''
    242. PROBLEM DESCRIPTION (https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/)
'''
def minAddToMakeValid(self, s: str) -> int:
    open_brackets, result = 0, 0
    for c in s:
        if c == '(':
            open_brackets +=1
        else:
            if open_brackets == 0:
                result+=1
            else:
                open_brackets-=1
    return result + open_brackets

'''
    243. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-repeating-character-replacement/)
'''
def characterReplacement(self, s: str, k: int) -> int:
    char_map, start_idx, n, result, end_idx, max_freq = defaultdict(int), 0, len(s), 0, 0, 0
    while end_idx<n:
        char_map[s[end_idx]]+=1
        max_freq = max(max_freq, char_map[s[end_idx]])
        if end_idx-start_idx+1-max_freq>k:
            char_map[s[start_idx]]-=1
            start_idx+=1
        result = max(result, end_idx-start_idx+1)
        end_idx+=1
    return result

'''
    244. PROBLEM DESCRIPTION (https://leetcode.com/problems/set-matrix-zeroes/)
'''
def setZeroes(self, matrix: list[list[int]]) -> None:
    """
    Do not return anything, modify matrix in-place instead.
    """
    m, n = len(matrix), len(matrix[0])
    row_set_flag, col_set_flag = [1]*m, [1]*n
    for i in range(m):
        for j in range(n):
            if matrix[i][j]==0:
                row_set_flag[i] = 0
                col_set_flag[j] = 0
    for i in range(m):
        if row_set_flag[i]==0:
            for j in range(n):
                matrix[i][j] = 0
    for j in range(n):
        if col_set_flag[j] == 0:
            for i in range(m):
                matrix[i][j] = 0

'''
    245. PROBLEM DESCRIPTION (https://leetcode.com/problems/non-overlapping-intervals/)
'''
def eraseOverlapIntervals(self, intervals: list[list[int]]) -> int:
    intervals.sort(key = lambda x: x[1])
    result, cur_end = 0, intervals[0][1]
    for interval in intervals[1:]:
        if interval[0]<cur_end:
            result+=1
        else:
            cur_end = interval[1]
    return result

'''
    246. PROBLEM DESCRIPTION (https://leetcode.com/problems/rotate-image/)
'''
def rotate(self, matrix: list[list[int]]) -> None:
    """
    Do not return anything, modify matrix in-place instead.
    """
    n = len(matrix)
    for cur_step in range(n//2):
        for idx in range(cur_step, n-cur_step-1):
            prev_value = matrix[cur_step][idx]
            matrix[cur_step][idx] = matrix[n-1-idx][cur_step]
            matrix[n-1-idx][cur_step] = matrix[n-1-cur_step][n-1-idx]
            matrix[n-1-cur_step][n-1-idx] = matrix[idx][n-1-cur_step]
            matrix[idx][n-1-cur_step] = prev_value

'''
    247. PROBLEM DESCRIPTION (https://leetcode.com/problems/pacific-atlantic-water-flow/)
'''
def pacificAtlantic(self, heights: list[list[int]]) -> list[list[int]]:
    m, n = len(heights), len(heights[0])
    
    def island_explorer(row, col, ocean_reachable):
        ocean_reachable[row][col] = True
        for d in directions:
            new_row, new_col = row+d[0], col+d[1]
            if new_row>-1 and new_row<m and new_col>-1 and new_col<n and heights[new_row][new_col]>=heights[row][col] and ocean_reachable[new_row][new_col] is None:
                island_explorer(new_row, new_col, ocean_reachable)
    
    pacific_reachable, atlantic_reachable, directions = [[None]*n for _ in range(m)], [[None]*n for _ in range(m)], [(0,-1),(-1,0),(1,0),(0,1)]
    for i in range(m):
        island_explorer(i, 0, pacific_reachable)
    for j in range(n):
        island_explorer(0, j, pacific_reachable)
    for i in range(m):
        island_explorer(i, n-1, atlantic_reachable)
    for j in range(n):
        island_explorer(m-1, j, atlantic_reachable)
    
    result = []
    for row_idx in range(m):
        for col_idx in range(n):
            if atlantic_reachable[row_idx][col_idx] and pacific_reachable[row_idx][col_idx]:
                result.append([row_idx, col_idx])
    return result

'''
    248. PROBLEM DESCRIPTION (https://leetcode.com/problems/insert-interval/)
'''
def insert(self, intervals: list[list[int]], newInterval: list[int]) -> list[list[int]]:
    n = len(intervals)
    i = 0
    res = []

    # Case 1: No overlapping before merging intervals
    while i < n and intervals[i][1] < newInterval[0]:
        res.append(intervals[i])
        i += 1

    # Case 2: Overlapping and merging intervals
    while i < n and newInterval[1] >= intervals[i][0]:
        newInterval[0] = min(newInterval[0], intervals[i][0])
        newInterval[1] = max(newInterval[1], intervals[i][1])
        i += 1
    res.append(newInterval)

    # Case 3: No overlapping after merging newInterval
    while i < n:
        res.append(intervals[i])
        i += 1

    return res

'''
    249. PROBLEM DESCRIPTION (https://leetcode.com/problems/squares-of-a-sorted-array/)
'''
def sortedSquares(self, nums: list[int]) -> list[int]:
    result, positive_idx, negative_idx, n = [], 0, 0, len(nums)
    while positive_idx<n and nums[positive_idx]<0:
        positive_idx+=1
    negative_idx = positive_idx-1
    while negative_idx>=0 and positive_idx<n:
        if nums[positive_idx]<(0-nums[negative_idx]):
            result.append(nums[positive_idx]**2)
            positive_idx+=1
        else:
            result.append(nums[negative_idx]**2)
            negative_idx-=1
    while positive_idx < n:
        result.append(nums[positive_idx]**2)
        positive_idx+=1
    while negative_idx>=0:
        result.append(nums[negative_idx]**2)
        negative_idx-=1
    return result

'''
    250. PROBLEM DESCRIPTION (https://leetcode.com/problems/longest-word-in-dictionary/)
'''
def longestWord(self, words: list[str]) -> str:
    class TrieNode:
        def __init__(self):
            self.charmap, self.isWord = {k:None for k in string.ascii_lowercase}, False
        def addWord(self, word):
            cur_node = self
            for c in word:
                if cur_node.charmap[c] is None:
                    cur_node.charmap[c] = TrieNode()
                cur_node = cur_node.charmap[c]
            cur_node.isWord = True
        
    def findLargestWord(cur_node, cur_str):
        if len(self.result) < len(cur_str):
            self.result = cur_str
        for c, next_node in cur_node.charmap.items():
            if next_node is not None and next_node.isWord:
                findLargestWord(next_node, cur_str+c)
    
    root, self.result = TrieNode(), ""
    for w in words:
        root.addWord(w)
    findLargestWord(root, "")
    return self.result

'''
    251. PROBLEM DESCRIPTION (https://leetcode.com/problems/all-possible-full-binary-trees/)
'''
def allPossibleFBT(self, n: int) -> list[TreeNode | None]:
    self.map_possibilities = {1:[TreeNode(0)]}
    if n%2==0:
        return []
    def compute_full_binary_trees(n):
        if n in self.map_possibilities:
            return self.map_possibilities[n]
        self.map_possibilities[n] = []
        for left_nodes in range(1, n-1):
            right_nodes = n-1-left_nodes
            left_possibilities = compute_full_binary_trees(left_nodes)
            right_possibilities = compute_full_binary_trees(right_nodes)
            for left_subtree in left_possibilities:
                for right_subtree in right_possibilities:
                    root = TreeNode()
                    root.left = left_subtree
                    root.right = right_subtree
                    self.map_possibilities[n].append(root)
        return self.map_possibilities[n]

    return compute_full_binary_trees(n)

'''
    252. PROBLEM DESCRIPTION (https://leetcode.com/problems/tiling-a-rectangle-with-the-fewest-squares/)
'''
def tilingRectangle(self, n: int, m: int) -> int:
    self.result, self.height_remaining = m*n, [n]*m
    
    def helper(num_blocks_placed):
        cur_max_height, start_idx = self.height_remaining[0], 0 
        for idx, x in enumerate(self.height_remaining):
            if x > cur_max_height:
                cur_max_height, start_idx = x, idx
        cur_max_height = max(self.height_remaining)
        if cur_max_height == 0:
            self.result = min(self.result, num_blocks_placed)
            return
        if num_blocks_placed+1>=self.result:
            return
        
        end_idx = start_idx
        while end_idx+1<m and self.height_remaining[end_idx+1]==cur_max_height:
            end_idx+=1
        max_square_size = min(end_idx-start_idx+1, cur_max_height)
        for square_side in range(max_square_size, 0, -1):
            self.height_remaining[start_idx: start_idx+square_side] = [cur_max_height-square_side]*square_side
            helper(num_blocks_placed+1)
            self.height_remaining[start_idx: start_idx+square_side] = [cur_max_height]*square_side
    
    helper(0)
    return self.result

'''
    253. PROBLEM DESCRIPTION (https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/)
'''
def numSubseq(self, nums: list[int], target: int) -> int:
    nums.sort()
    result, left_idx, right_idx, n, modval = 0, 0, len(nums)-1, len(nums), 10**9+7
    while left_idx <= right_idx:
        while right_idx>=left_idx and nums[left_idx]+nums[right_idx]>target:
            right_idx-=1
        count_elements = right_idx-left_idx+1
        if count_elements>0:
            result = (result+(pow(2, count_elements-1, modval))) % modval
        left_idx+=1
    return result

'''
    254. PROBLEM DESCRIPTION (https://leetcode.com/problems/repeated-dna-sequences/)
'''
def findRepeatedDnaSequences(self, s: str) -> list[str]:
    visited_set, result_set, n = set(), set(), len(s)
    for i in range(n-9):
        cur_str = s[i:i+10]
        if cur_str not in visited_set:
            visited_set.add(cur_str)
        else:
            result_set.add(cur_str)
    return list(result_set)

'''
    255. PROBLEM DESCRIPTION (https://leetcode.com/problems/k-closest-points-to-origin/)
'''
def kClosest(self, points: list[list[int]], k: int) -> list[list[int]]:
    result = []
    for p in points:
        heapq.heappush(result, [-(p[0]**2 +p[1]**2), p[0], p[1]])
        if len(result)>k:
            heapq.heappop(result)
    
    return [[ext_p[1], ext_p[2]] for ext_p in result]

'''
    256. PROBLEM DESCRIPTION (https://leetcode.com/problems/sort-array-by-parity/)
'''
def sortArrayByParity(self, nums: list[int]) -> list[int]:
    left_idx, right_idx = 0, len(nums)-1
    while left_idx < right_idx:
        if nums[left_idx]%2==0:
            left_idx+=1
        elif nums[right_idx]%2!=0:
            right_idx-=1
        else:
            nums[left_idx], nums[right_idx] = nums[right_idx], nums[left_idx]
            left_idx, right_idx = left_idx+1, right_idx-1
    return nums

'''
    257. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximum-score-from-performing-multiplication-operations/)
'''
def maximumScore(self, nums: list[int], multipliers: list[int]) -> int:
    n, m = len(nums), len(multipliers)
    dp = [[float('-inf')] * (m+1) for _ in range(m+1)]
    dp[0][0] = 0

    for multiplier_cur_count in range(1, m+1):
        cur_mult = multipliers[multiplier_cur_count-1]

        for elements_from_front in range(multiplier_cur_count+1):
            elements_from_rear = multiplier_cur_count - elements_from_front

            # Pick from front
            if elements_from_front > 0:
                dp[multiplier_cur_count][elements_from_front] = max(
                    dp[multiplier_cur_count][elements_from_front],
                    dp[multiplier_cur_count-1][elements_from_front-1]
                    + nums[elements_from_front-1] * cur_mult
                )

            # Pick from rear
            if elements_from_rear > 0:
                dp[multiplier_cur_count][elements_from_front] = max(
                    dp[multiplier_cur_count][elements_from_front],
                    dp[multiplier_cur_count-1][elements_from_front]
                    + nums[n-elements_from_rear] * cur_mult
                )
    return max(dp[m])

'''
    258. PROBLEM DESCRIPTION (https://leetcode.com/problems/largest-perimeter-triangle/)
'''
def largestPerimeter(self, nums: list[int]) -> int:
        nums.sort()
        for i in range(len(nums)-3, -1, -1):
            if nums[i]+nums[i+1]>nums[i+2]:
                return nums[i]+nums[i+1]+nums[i+2]
        return 0

'''
    259. PROBLEM DESCRIPTION (https://leetcode.com/problems/duplicate-zeros/)
'''
def duplicateZeros(self, arr: list[int]) -> None:
    """
    Do not return anything, modify arr in-place instead.
    """
    total_count, n, idx = 0, len(arr), 0
    while total_count < n:
        if arr[idx] == 0:
            total_count+=2
        else:
            total_count+=1
        idx+=1
    idx-=1
    total_count-=1
    for i in range(idx, -1, -1):
        if arr[i]==0:
            if total_count==n:
                total_count-=1
            else:
                arr[total_count] = 0
                total_count-=1
        arr[total_count] = arr[i]
        total_count-=1

'''
    260. PROBLEM DESCRIPTION (https://leetcode.com/problems/relative-sort-array/)
'''
def relativeSortArray(self, arr1: list[int], arr2: list[int]) -> list[int]:
    arr1_map, result, result_idx, arr2_set = Counter(arr1), [0]*len(arr1), 0, set(arr2)
    for x in arr2:
        cur_occurrence_count = arr1_map.get(x, 0)
        for i in range(cur_occurrence_count):
            result[result_idx] = x
            result_idx+=1
    unsorted_start_idx = result_idx
    for x in arr1:
        if x not in arr2_set:
            result[result_idx] = x
            result_idx+=1
    result[unsorted_start_idx:] = sorted(result[unsorted_start_idx:])
    return result

'''
    261. PROBLEM DESCRIPTION (https://leetcode.com/discuss/interview-question/1469039/Amazon-OA-CountMaximumTeams/1086834)
'''
def CountMaximumTeams(self, skills: list[int], maxSkillDifference: int, teamSize: int)-> int:
    skills.sort()
    idx, result, n = 0, 0, len(skills)
    while idx+teamSize<=n:
        if skills[idx+teamSize-1] - skills[idx] <= maxSkillDifference:
            result+=1
            idx+=teamSize
        else:
            idx+=1
    return result

'''
    262. PROBLEM DESCRIPTION (https://leetcode.com/discuss/interview-question/1501685/AMAZON-or-OA-or-Find-Valid-Discount-Coupons)
'''
def findValidCoupons(self, coupon: str)->bool:
    dq = deque()
    for c in coupon:
        if dq and c == dq[-1]:
            dq.pop()
        else:
            dq.append(c)
    return len(dq)==0

'''
    263. PROBLEM DESCRIPTION (https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/)
'''
def countComponents(self, n: int, edges: list[list[int]]) -> int:
    self.parent = list(range(n))
    
    def getParent(x):
        parent_x = self.parent[x]
        if parent_x != x:
            parent_x = getParent(parent_x)
        self.parent[x] = parent_x
        return parent_x

    def union(x, y):
        parent_x, parent_y = getParent(x), getParent(y)
        self.parent[parent_x] = parent_y 
    
    result = n
    for e in edges:
        if getParent(e[0]) != getParent(e[1]):
            union(e[0], e[1])
            result-=1
    return result

'''
    265. PROBLEM DESCRIPTION (https://leetcode.com/problems/count-nice-pairs-in-an-array/)
'''
def countNicePairs(self, nums: list[int]) -> int:
    map_count, result, modval = defaultdict(int), 0, 1_000_000_007
    for num in nums:
        rev_x, x, mult_factor = 0, num, 1
        while x>0:
            rev_x = rev_x*10 + x%10
            mult_factor*=10
            x//=10
        map_count[num-rev_x]+=1
    for val in map_count.values():
        result = (result + (val*(val-1)/2)%modval)%modval
    return int(result)

'''
    266. PROBLEM DESCRIPTION (https://leetcode.com/problems/rotating-the-box/)
'''
def rotateTheBox(self, boxGrid: list[list[str]]) -> list[list[str]]:
    m, n = len(boxGrid), len(boxGrid[0])
    result = [['.']*m for _ in range(n)]
    for row_idx in range(m):
        result_row = n
        for col_idx in range(n-1, -1, -1):
            cur_cell = boxGrid[row_idx][col_idx]
            if cur_cell == '*':
                result_row = col_idx
                result[result_row][m-1-row_idx] = cur_cell
            elif cur_cell == '#':
                result_row-=1
                result[result_row][m-1-row_idx] = cur_cell
    return result

'''
    266_2. PROBLEM DESCRIPTION (https://leetcode.com/problems/squirrel-simulation/description/)
'''
def minDistance(self, height: int, width: int, tree: list[int], squirrel: list[int], nuts: list[list[int]]) -> int:

    def get_dist_bw_points(x: list[int], y: list[int])-> int:
        return abs(x[0]-y[0]) + abs(x[1]-y[1])

    min_path_distance = get_dist_bw_points(squirrel,nuts[0]) - get_dist_bw_points(tree, nuts[0])
    total_dist = 2*get_dist_bw_points(tree, nuts[0])
    for nut in nuts[1:]:
        cur_squirrel_dist, cur_tree_dist = get_dist_bw_points(squirrel, nut), get_dist_bw_points(nut, tree)
        cur_min_path_dist = cur_squirrel_dist - cur_tree_dist
        if cur_min_path_dist < min_path_distance:
            min_path_distance= cur_min_path_dist
        total_dist += 2*cur_tree_dist
    return total_dist + min_path_distance

'''
    267. PROBLEM DESCRIPTION (https://leetcode.com/problems/maximal-network-rank/)
'''
def maximalNetworkRank(self, n: int, roads: list[list[int]]) -> int:
    adj_matrix, node_rank_list, result = [[0]*n for _ in range(n)], [0]*n, 0
    for r in roads:
        adj_matrix[r[0]][r[1]] = 1
        adj_matrix[r[1]][r[0]] = 1
        node_rank_list[r[0]]+=1
        node_rank_list[r[1]]+=1
    for i in range(n):
        for j in range(i+1, n):
            result = max(result, node_rank_list[i]+node_rank_list[j]- (1 if adj_matrix[i][j]==1 else 0))
    return result

'''
    268. PROBLEM DESCRIPTION (https://leetcode.com/problems/unique-paths-iii/)
'''
def uniquePathsIII(self, grid: list[list[int]]) -> int:
    m, n, directions = len(grid), len(grid[0]), [(0,1),(1,0),(-1,0),(0,-1)]
    self.visited = [[False] * n for _ in range(m)]
    start_row, start_col, destination_row, destination_col, total_squares_remaining = 0, 0, 0, 0, 0
    for row_idx in range(m):
        for col_idx in range(n):
            cell = grid[row_idx][col_idx]
            if cell == -1:
                continue
            total_squares_remaining +=1
            if cell == 1:
                start_row, start_col = row_idx, col_idx
            elif cell == 2:
                destination_row, destination_col = row_idx, col_idx

    def bfs(row, col, total_squares_remaining):
        if total_squares_remaining == 1:
            return 1
        if row ==start_row and col==start_col:
            return 0
        self.visited[row][col] = True
        cur_paths = 0
        for d in directions:
            new_row, new_col = row+d[0], col+d[1]
            if new_row>-1 and new_col>-1 and new_row<m and new_col<n and not self.visited[new_row][new_col] and grid[new_row][new_col]!=-1:
                cur_paths += bfs(new_row, new_col, total_squares_remaining-1)
        self.visited[row][col] = False
        return cur_paths

    return bfs(destination_row, destination_col, total_squares_remaining)

'''
    269. PROBLEM DESCRIPTION (https://leetcode.com/problems/clone-graph/)
'''
def cloneGraph(self, node: Optional['Node']) -> Optional['Node']:
    self.duplicate_map = {}

    def dfs_createNode(node):
        if not node:
            return None
        cur_val = node.val
        if cur_val in self.duplicate_map:
            return self.duplicate_map[cur_val]
        duplicate_node = Node(cur_val)
        self.duplicate_map[cur_val] = duplicate_node
        for x in node.neighbors:
            duplicate_node.neighbors.append(dfs_createNode(x))
        return duplicate_node
    
    return dfs_createNode(node)

'''
    270. PROBLEM DESCRIPTION (https://leetcode.com/problems/integer-to-english-words/)
'''
def numberToWords(self, num: int) -> str:
    under_ten_list = ["", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"]
    under_twenty_list = ["Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"]
    under_hundred_list = ["", "Ten", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"]

    def count_helper(num: int)->str:
        if num <10:
            return under_ten_list[num]
        elif num <20:
            return under_twenty_list[num-10]
        elif num<100:
            return (under_hundred_list[num//10]+" "+count_helper(num%10)).strip()
        elif num<1000:
            return (under_ten_list[num//100] + " Hundred "+ count_helper(num%100)).strip()
        elif num<1_000_000:
            return (count_helper(num//1000) + " Thousand "+ count_helper(num%1000)).strip()
        elif num<1_000_000_000:
            return (count_helper(num//1_000_000) + " Million "+ count_helper(num%1_000_000)).strip()
        else:
            return (count_helper(num//1_000_000_000) + " Billion "+ count_helper(num%1_000_000_000)).strip()

    if num == 0:
        return "Zero"
    return count_helper(num)

'''
    271. PROBLEM DESCRIPTION (https://leetcode.com/problems/meeting-rooms-ii/)
'''
def minMeetingRooms(self, intervals: list[list[int]]) -> int:
    intervals.sort()
    myheap, result = [], 0
    for interval in intervals:
        while myheap and myheap[0]<=interval[0]:
            heapq.heappop(myheap)
        heapq.heappush(myheap, interval[1])
        result = max(result, len(myheap))
    return result

'''
    272. PROBLEM DESCRIPTION (https://leetcode.com/problems/the-maze-ii/)
'''
def shortestDistance(self, maze: list[list[int]], start: list[int], destination: list[int]) -> int:
    directions, visited_map, result, m, n, myheap = [(1,0),(0,1),(-1,0),(0,-1)] , {}, -1, len(maze), len(maze[0]), [(0,start[0], start[1])]
    
    if maze[start[0]][start[1]]==1 or maze[destination[0]][destination[1]]==1:
        return -1
    while myheap:
        popped_distance, popped_row, popped_col = heapq.heappop(myheap)
        if popped_distance > visited_map.get(popped_row*n+popped_col, m*n):
            continue
        if popped_row == destination[0] and popped_col == destination[1]:
            if result == -1 or result > popped_distance:
                result = popped_distance
            return result
        visited_map[popped_row*n +popped_col]=popped_distance
        for d in directions:
            cur_row, cur_col, reached_row, reached_col = popped_row+d[0], popped_col+d[1], popped_row, popped_col
            while cur_row < m and cur_row>=0 and cur_col<n and cur_col>=0 and maze[cur_row][cur_col]==0:
                reached_row, reached_col = cur_row, cur_col
                cur_row, cur_col = cur_row+d[0], cur_col+d[1]
            current_cost = popped_distance+abs(reached_row-popped_row)+abs(reached_col-popped_col)
            if reached_row*n+reached_col not in visited_map or current_cost<visited_map[reached_row*n+reached_col]:
                heapq.heappush(myheap, (current_cost, reached_row, reached_col))
    return -1

'''
    273. PROBLEM DESCRIPTION (https://leetcode.com/problems/swap-nodes-in-pairs/)
'''
def swapPairs(self, head: ListNode | None) -> ListNode | None:
    if head is None or head.next is None:
        return head
    dummy_head, return_node = ListNode(), head.next
    dummy_head.next = head
    while dummy_head.next is not None and dummy_head.next.next is not None:
        first_node, second_node = dummy_head.next, dummy_head.next.next
        first_node.next = second_node.next
        second_node.next = first_node
        dummy_head.next = second_node
        dummy_head = first_node
    return return_node

'''
    273_2. PROBLEM DESCRIPTION (https://leetcode.com/problems/4sum/)
'''
def fourSum(self, nums: list[int], target: int) -> list[list[int]]:
    nums.sort()
    n, result = len(nums), []
    for idx1 in range(n-3):
        if idx1>0 and nums[idx1-1]==nums[idx1]:
            continue
        for idx2 in range(idx1+1, n-2):
            if idx2-1>idx1 and nums[idx2-1]==nums[idx2]:
                continue
            remaining_target = target - nums[idx1] - nums[idx2]
            idx3, idx4 = idx2+1, n-1
            while idx3<idx4:
                cur_sum = nums[idx3]+nums[idx4]
                if remaining_target < cur_sum:
                    idx4-=1
                elif remaining_target > cur_sum:
                    idx3+=1
                elif idx4-1>idx3 and nums[idx4]==nums[idx4-1]:
                    idx4-=1
                elif idx3+1<idx4  and nums[idx3]==nums[idx3+1]:
                    idx3+=1
                else:
                    result.append([nums[idx1], nums[idx2], nums[idx3], nums[idx4]])
                    idx3+=1
                    idx4-=1
    return result

'''
    274. PROBLEM DESCRIPTION (https://leetcode.com/problems/reverse-nodes-in-k-group/)
'''
def reverseKGroup(self, head: ListNode | None, k: int) -> ListNode | None:
    prev, new_last_node, next_node = None, head, head
    for i in range(k):
        if not next_node:
            return head
        next_node = next_node.next
    
    for i in range(k):
        next_node, head.next = head.next, prev
        prev, head = head, next_node

    new_last_node.next = self.reverseKGroup(head, k)
    return prev

'''
    275. PROBLEM DESCRIPTION (https://leetcode.com/problems/jump-game-ii/)
'''
def jump(self, nums: list[int]) -> int:
    n = len(nums)
    dp = [n+1]*n
    dp[0] = 0
    for i, x in enumerate(nums):
        for update_idx in range(i+1, min(i+x+1, n)):
            dp[update_idx] = min(dp[update_idx], dp[i]+1)
    return dp[n-1]

'''
    276. PROBLEM DESCRIPTION (https://leetcode.com/problems/rotate-list/)
'''
def rotateRight(self, head: ListNode | None, k: int) -> ListNode | None:
    if k==0 or not head:
        return head
    slow_ptr, fast_ptr, size_list = head, head, 1
    while fast_ptr.next:
        size_list+=1
        fast_ptr = fast_ptr.next
    k %= size_list
    if k==0:
        return head
    fast_ptr.next = head
    offset_size = size_list - k
    for _ in range(offset_size-1):
        slow_ptr = slow_ptr.next
    new_head, slow_ptr.next = slow_ptr.next, None
    return new_head

'''
    277. PROBLEM DESCRIPTION (https://leetcode.com/problems/same-tree/)
'''
def isSameTree(self, p: TreeNode | None, q: TreeNode | None) -> bool:
    if not p and not q:
        return True
    if not p or not q:
        return False
    return p.val==q.val and self.isSameTree(p.left, q.left) and self.isSameTree(p.right, q.right)

'''
    278. PROBLEM DESCRIPTION (https://leetcode.com/problems/wildcard-matching/)
'''
def isMatch(self, s: str, p: str) -> bool:
    s_index, p_index, s_len, p_len = 0, 0, len(s), len(p)
    star_position, cur_match_idx = -1, 0
    while s_index < s_len:
        cur_s = s[s_index]
        if p_index<p_len and (cur_s == p[p_index] or p[p_index]=='?'):
            p_index+=1
            s_index+=1
        elif p_index<p_len and p[p_index]=='*':
            star_position = p_index
            cur_match_idx = s_index
            p_index+=1
        elif star_position!=-1:
            cur_match_idx+=1
            s_index = cur_match_idx
            p_index = star_position+1
        else:
            return False
    while p_index<p_len and p[p_index]=='*':
        p_index+=1
    return p_index==p_len

'''
    279. PROBLEM DESCRIPTION (https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/)
'''
def buildTree(self, preorder: list[int], inorder: list[int]) -> TreeNode | None:
    self.preorder_idx = 0
    def helper(inorder_idx_start: int, inorder_idx_end: int)->int:
        if inorder_idx_start>inorder_idx_end:
            return None
        cur_inorder_idx = inorder_idx_start
        while cur_inorder_idx < inorder_idx_end and inorder[cur_inorder_idx]!=preorder[self.preorder_idx]:
            cur_inorder_idx+=1
        root = TreeNode(preorder[self.preorder_idx])
        self.preorder_idx+=1
        root.left = helper(inorder_idx_start, cur_inorder_idx-1)
        root.right = helper(cur_inorder_idx+1 , inorder_idx_end)
        return root
    
    return helper(0, len(preorder)-1)

'''
    280. PROBLEM DESCRIPTION (https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/)
'''
def buildTree(self, inorder: list[int], postorder: list[int]) -> TreeNode | None:
    self.postorder_idx, val_map = len(postorder)-1, {x:i for i,x in enumerate(inorder)}

    def helper(inorder_start_idx: int, inorder_end_idx: int)->TreeNode:
        if inorder_start_idx > inorder_end_idx:
            return None
        cur_num = postorder[self.postorder_idx]
        mid_point, root = val_map[cur_num], TreeNode(cur_num)
        self.postorder_idx-=1
        root.right = helper(mid_point+1, inorder_end_idx)
        root.left = helper(inorder_start_idx, mid_point-1)
        return root

    return helper(0, self.postorder_idx)

def main():
    print("Entering Main")
    return 0

if __name__=="__main__":
    main()