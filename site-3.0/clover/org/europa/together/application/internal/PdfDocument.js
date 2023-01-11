var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":19,"id":1474,"methods":[{"el":14,"sc":5,"sl":12},{"el":18,"sc":5,"sl":16}],"name":"PdfDocument","sl":10}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_1":{"methods":[{"sl":12},{"sl":16}],"name":"removePages","pass":true,"statements":[{"sl":13},{"sl":17}]},"test_191":{"methods":[{"sl":12}],"name":"loadAndWritePdf","pass":true,"statements":[{"sl":13}]},"test_209":{"methods":[{"sl":12}],"name":"loadPdf","pass":true,"statements":[{"sl":13}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [209, 191, 1], [209, 191, 1], [], [], [1], [1], [], []]
