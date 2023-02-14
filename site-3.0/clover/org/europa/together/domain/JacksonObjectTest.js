var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":50,"id":4589,"methods":[{"el":17,"sc":5,"sl":10},{"el":21,"sc":5,"sl":19},{"el":25,"sc":5,"sl":23},{"el":29,"sc":5,"sl":27},{"el":33,"sc":5,"sl":31},{"el":37,"sc":5,"sl":35},{"el":41,"sc":5,"sl":39},{"el":45,"sc":5,"sl":43},{"el":49,"sc":5,"sl":47}],"name":"JacksonObjectTest","sl":3}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_107":{"methods":[{"sl":19},{"sl":23},{"sl":27},{"sl":31},{"sl":35},{"sl":39},{"sl":43},{"sl":47}],"name":"serializeObjectToJson","pass":true,"statements":[{"sl":20},{"sl":24},{"sl":28},{"sl":32},{"sl":36},{"sl":40},{"sl":44},{"sl":48}]},"test_127":{"methods":[{"sl":10},{"sl":19},{"sl":27},{"sl":35},{"sl":43}],"name":"failSerializeObjectToJson","pass":true,"statements":[{"sl":12},{"sl":20},{"sl":28},{"sl":36},{"sl":44}]},"test_167":{"methods":[{"sl":10},{"sl":23},{"sl":31},{"sl":39},{"sl":47}],"name":"deserializeJsonToObject","pass":true,"statements":[{"sl":12},{"sl":24},{"sl":32},{"sl":40},{"sl":48}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [167, 127], [], [167, 127], [], [], [], [], [], [], [127, 107], [127, 107], [], [], [167, 107], [167, 107], [], [], [127, 107], [127, 107], [], [], [167, 107], [167, 107], [], [], [127, 107], [127, 107], [], [], [167, 107], [167, 107], [], [], [127, 107], [127, 107], [], [], [167, 107], [167, 107], [], []]
