var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":27,"id":2084,"methods":[{"el":16,"sc":5,"sl":14},{"el":26,"sc":5,"sl":24}],"name":"JsonProcessingException","sl":6}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_346":{"methods":[{"sl":24}],"name":"failDeserializeJsonToObject","pass":true,"statements":[{"sl":25}]},"test_360":{"methods":[{"sl":14},{"sl":24}],"name":"exceptionObject","pass":true,"statements":[{"sl":25}]},"test_405":{"methods":[{"sl":24}],"name":"failDeserializeJsonAsObjectList","pass":true,"statements":[{"sl":25}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [360], [], [], [], [], [], [], [], [], [], [360, 346, 405], [360, 346, 405], [], []]
