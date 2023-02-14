var clover = new Object();

// JSON: {classes : [{name, id, sl, el,  methods : [{sl, el}, ...]}, ...]}
clover.pageData = {"classes":[{"el":21,"id":1699,"methods":[{"el":15,"sc":5,"sl":13},{"el":20,"sc":5,"sl":17}],"name":"CipherAlgorithm","sl":6}]}

// JSON: {test_ID : {"methods": [ID1, ID2, ID3...], "name" : "testXXX() void"}, ...};
clover.testTargets = {"test_113":{"methods":[{"sl":17}],"name":"loadPublicKeyRsaFromFile","pass":true,"statements":[{"sl":19}]},"test_199":{"methods":[{"sl":17}],"name":"loadPrivateRsaKeyFromFile","pass":true,"statements":[{"sl":19}]},"test_306":{"methods":[{"sl":17}],"name":"writeKeyPairToFileInHomeDir","pass":true,"statements":[{"sl":19}]},"test_349":{"methods":[{"sl":13},{"sl":17}],"name":"enumValues","pass":true,"statements":[{"sl":14},{"sl":19}]},"test_385":{"methods":[{"sl":17}],"name":"calculateRsaKeyPair","pass":true,"statements":[{"sl":19}]},"test_386":{"methods":[{"sl":17}],"name":"getMaxKeySize","pass":true,"statements":[{"sl":19}]},"test_400":{"methods":[{"sl":17}],"name":"writeKeyPairToFile","pass":true,"statements":[{"sl":19}]}}

// JSON: { lines : [{tests : [testid1, testid2, testid3, ...]}, ...]};
clover.srcFileLines = [[], [], [], [], [], [], [], [], [], [], [], [], [], [349], [349], [], [], [385, 349, 400, 386, 113, 306, 199], [], [385, 349, 400, 386, 113, 306, 199], [], []]
