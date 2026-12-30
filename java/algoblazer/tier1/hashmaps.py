def twoSum(nums: list[int], target: int) -> list[int]:
    _map: dict[int, int] = {}

    for i, n in enumerate(nums):
        complement = target - n

        if complement in _map:
            return [_map[complement], i]

        _map[n] = i
    return []
