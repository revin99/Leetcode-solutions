class Solution:
    def productExceptSelf(self, nums: list[int]) -> list[int]:

        n = len(nums)
        pre = [1]*n
        post = [1]*n
        ans = [1]*n

        for i in range(1,n):
            pre[i]=pre[i-1]*nums[i-1]
        
        for i in range(n-2,-1,-1):
            post[i]=post[i+1]*nums[i+1]

        for i in range(0,n):
            ans[i]=pre[i]*post[i]

        return ans

        