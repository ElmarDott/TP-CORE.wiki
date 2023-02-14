var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":38,"id":1691,"methods":[{"el":22,"sc":5,"sl":19},{"el":32,"sc":5,"sl":29},{"el":37,"sc":5,"sl":34}],"name":"ByteOrderMark","sl":6}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_123":{"methods":[{"sl":19}],"name":"enumName","pass":true,"statements":[{"sl":20},{"sl":21}]},"test_13":{"methods":[{"sl":34}],"name":"readFileStream","pass":true,"statements":[{"sl":36}]},"test_158":{"methods":[{"sl":29}],"name":"getBytes","pass":true,"statements":[{"sl":30},{"sl":31}]},"test_26":{"methods":[{"sl":29},{"sl":34}],"name":"removeUtf16LeBom","pass":true,"statements":[{"sl":30},{"sl":31},{"sl":36}]},"test_33":{"methods":[{"sl":29},{"sl":34}],"name":"withoutBom","pass":true,"statements":[{"sl":30},{"sl":31},{"sl":36}]},"test_366":{"methods":[{"sl":29},{"sl":34}],"name":"removeUtf16BeBom","pass":true,"statements":[{"sl":30},{"sl":31},{"sl":36}]},"test_75":{"methods":[{"sl":29},{"sl":34}],"name":"removeUtf32LeBom","pass":true,"statements":[{"sl":30},{"sl":31},{"sl":36}]},"test_78":{"methods":[{"sl":34}],"name":"enumValues","pass":true,"statements":[{"sl":36}]},"test_82":{"methods":[{"sl":29},{"sl":34}],"name":"removeUtf32BeBom","pass":true,"statements":[{"sl":30},{"sl":31},{"sl":36}]},"test_95":{"methods":[{"sl":29},{"sl":34}],"name":"removeUtf8Bom","pass":true,"statements":[{"sl":30},{"sl":31},{"sl":36}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [], [123], [123], [123], [], [], [], [], [], [], [], [158, 33, 26, 75, 95, 82, 366], [158, 33, 26, 75, 95, 82, 366], [158, 33, 26, 75, 95, 82, 366], [], [], [13, 78, 33, 26, 75, 95, 82, 366], [], [13, 78, 33, 26, 75, 95, 82, 366], [], []]
