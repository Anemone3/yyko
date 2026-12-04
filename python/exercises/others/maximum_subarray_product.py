# ref: https://algoblazer.com/submissions/f03166dc-1feb-4e88-a90c-95c81c3d1a81

def maximumSubarrayProduct(nums: list[int]) -> int:
    max_product = nums[0]
    current_max = max_product
    current_min = max_product

    for i in range(1, len(nums)):
        n = nums[i]

        a = current_max * n
        b = current_min * n

        current_max = max(n, a, b)
        current_min = min(n, a, b)

        max_product = max(max_product, current_max)
    return max_product
