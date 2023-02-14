/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.domain;

import static com.google.code.beanmatchers.BeanMatchers.*;
import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import java.util.Set;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

@SuppressWarnings("unchecked")
public class ConfigurationDOTest {static class __CLR4_4_13gq3gqldd9g14a{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540995L,8589935092L,4583,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(ConfigurationDOTest.class);

    private static Validator validate
            = Validation.buildDefaultValidatorFactory().getValidator();

    private String key = "key";
    private String value = "value";
    private String defaultValue = "default";
    private String modulName = "module";
    private String configSet = "configuration";
    private String version = "1.0";
    private boolean deprecated = true;
    private boolean mandatory = false;
    private String comment = "no comment";

    @Test
    void prePersist() {__CLR4_4_13gq3gqldd9g14a.R.globalSliceStart(getClass().getName(),4490);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1w03z6g3gq();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13gq3gqldd9g14a.R.rethrow($CLV_t2$);}finally{__CLR4_4_13gq3gqldd9g14a.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.ConfigurationDOTest.prePersist",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4490,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1w03z6g3gq(){try{__CLR4_4_13gq3gqldd9g14a.R.inc(4490);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4491);LOGGER.log("TEST CASE: prePersist", LogLevel.DEBUG);

        __CLR4_4_13gq3gqldd9g14a.R.inc(4492);ConfigurationDO domainObject = new ConfigurationDO();
        __CLR4_4_13gq3gqldd9g14a.R.inc(4493);domainObject.prePersist();

        __CLR4_4_13gq3gqldd9g14a.R.inc(4494);assertNotNull(domainObject);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4495);assertEquals("default", domainObject.getConfigurationSet());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4496);assertEquals("NIL", domainObject.getDefaultValue());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4497);assertEquals(false, domainObject.isDeprecated());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4498);assertEquals(false, domainObject.isMandatory());
    }finally{__CLR4_4_13gq3gqldd9g14a.R.flushNeeded();}}

    @Test
    void domainObject() {__CLR4_4_13gq3gqldd9g14a.R.globalSliceStart(getClass().getName(),4499);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1yh3pbq3gz();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13gq3gqldd9g14a.R.rethrow($CLV_t2$);}finally{__CLR4_4_13gq3gqldd9g14a.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.ConfigurationDOTest.domainObject",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4499,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1yh3pbq3gz(){try{__CLR4_4_13gq3gqldd9g14a.R.inc(4499);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4500);LOGGER.log("TEST CASE: domainObject", LogLevel.DEBUG);

        __CLR4_4_13gq3gqldd9g14a.R.inc(4501);assertThat(ConfigurationDO.class, hasValidBeanConstructor());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4502);assertThat(ConfigurationDO.class, hasValidBeanToString());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4503);assertThat(ConfigurationDO.class, hasValidBeanHashCodeFor("key", "modulName", "version"));
        __CLR4_4_13gq3gqldd9g14a.R.inc(4504);assertThat(ConfigurationDO.class, hasValidBeanEqualsFor("key", "modulName", "version"));
    }finally{__CLR4_4_13gq3gqldd9g14a.R.flushNeeded();}}

    @Test
    void hasValidGetter() {__CLR4_4_13gq3gqldd9g14a.R.globalSliceStart(getClass().getName(),4505);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1uftadw3h5();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13gq3gqldd9g14a.R.rethrow($CLV_t2$);}finally{__CLR4_4_13gq3gqldd9g14a.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.ConfigurationDOTest.hasValidGetter",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4505,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1uftadw3h5(){try{__CLR4_4_13gq3gqldd9g14a.R.inc(4505);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4506);LOGGER.log("TEST CASE: hasValidGetter", LogLevel.DEBUG);

        __CLR4_4_13gq3gqldd9g14a.R.inc(4507);ConfigurationDO domainObject = new ConfigurationDO();
        __CLR4_4_13gq3gqldd9g14a.R.inc(4508);domainObject.setComment("comment");
        __CLR4_4_13gq3gqldd9g14a.R.inc(4509);domainObject.setConfigurationSet(configSet);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4510);domainObject.setDefaultValue(defaultValue);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4511);domainObject.setKey(key);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4512);domainObject.setModulName(modulName);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4513);domainObject.setValue(value);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4514);domainObject.setVersion(version);

        __CLR4_4_13gq3gqldd9g14a.R.inc(4515);assertEquals("comment", domainObject.getComment());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4516);assertEquals(configSet, domainObject.getConfigurationSet());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4517);assertEquals(defaultValue, domainObject.getDefaultValue());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4518);assertEquals(key, domainObject.getKey());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4519);assertEquals(modulName, domainObject.getModulName());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4520);assertNotNull(domainObject.getUuid());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4521);assertEquals(value, domainObject.getValue());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4522);assertEquals(version, domainObject.getVersion());
    }finally{__CLR4_4_13gq3gqldd9g14a.R.flushNeeded();}}

    @Test
    void createDomainObjectBySetter() {__CLR4_4_13gq3gqldd9g14a.R.globalSliceStart(getClass().getName(),4523);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_19un96s3hn();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13gq3gqldd9g14a.R.rethrow($CLV_t2$);}finally{__CLR4_4_13gq3gqldd9g14a.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.ConfigurationDOTest.createDomainObjectBySetter",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4523,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_19un96s3hn(){try{__CLR4_4_13gq3gqldd9g14a.R.inc(4523);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4524);LOGGER.log("TEST CASE: createDomainObjectBySetter", LogLevel.DEBUG);

        __CLR4_4_13gq3gqldd9g14a.R.inc(4525);ConfigurationDO domainObject = new ConfigurationDO();
        __CLR4_4_13gq3gqldd9g14a.R.inc(4526);domainObject.setKey(key);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4527);domainObject.setModulName(modulName);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4528);domainObject.setVersion(version);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4529);domainObject.setConfigurationSet(configSet);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4530);domainObject.setDefaultValue(defaultValue);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4531);domainObject.setValue(value);

        __CLR4_4_13gq3gqldd9g14a.R.inc(4532);assertNotNull(domainObject);

        __CLR4_4_13gq3gqldd9g14a.R.inc(4533);Set<ConstraintViolation<ConfigurationDO>> result
                = validate.validate(domainObject);

        __CLR4_4_13gq3gqldd9g14a.R.inc(4534);assertTrue(result.isEmpty());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4535);assertEquals(0, result.size());
    }finally{__CLR4_4_13gq3gqldd9g14a.R.flushNeeded();}}

    @Test
    void correctBeanConstruction() {__CLR4_4_13gq3gqldd9g14a.R.globalSliceStart(getClass().getName(),4536);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1hro7vy3i0();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13gq3gqldd9g14a.R.rethrow($CLV_t2$);}finally{__CLR4_4_13gq3gqldd9g14a.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.ConfigurationDOTest.correctBeanConstruction",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4536,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1hro7vy3i0(){try{__CLR4_4_13gq3gqldd9g14a.R.inc(4536);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4537);LOGGER.log("TEST CASE: correctBeanConstruction", LogLevel.DEBUG);

        __CLR4_4_13gq3gqldd9g14a.R.inc(4538);ConfigurationDO domainObject;

        __CLR4_4_13gq3gqldd9g14a.R.inc(4539);domainObject = new ConfigurationDO(key, value, modulName, version);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4540);domainObject.prePersist();
        __CLR4_4_13gq3gqldd9g14a.R.inc(4541);assertNotNull(domainObject);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4542);assertEquals(0, validate.validate(domainObject).size());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4543);assertTrue(validate.validate(domainObject).isEmpty());

        __CLR4_4_13gq3gqldd9g14a.R.inc(4544);domainObject = new ConfigurationDO(key, null, modulName, version);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4545);domainObject.prePersist();
        __CLR4_4_13gq3gqldd9g14a.R.inc(4546);assertNotNull(domainObject);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4547);assertEquals(0, validate.validate(domainObject).size());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4548);assertTrue(validate.validate(domainObject).isEmpty());
    }finally{__CLR4_4_13gq3gqldd9g14a.R.flushNeeded();}}

    @Test
    void isEqual() {__CLR4_4_13gq3gqldd9g14a.R.globalSliceStart(getClass().getName(),4549);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1b0c7xt3id();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13gq3gqldd9g14a.R.rethrow($CLV_t2$);}finally{__CLR4_4_13gq3gqldd9g14a.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.ConfigurationDOTest.isEqual",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4549,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1b0c7xt3id(){try{__CLR4_4_13gq3gqldd9g14a.R.inc(4549);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4550);LOGGER.log("TEST CASE: isEqual", LogLevel.DEBUG);

        __CLR4_4_13gq3gqldd9g14a.R.inc(4551);ConfigurationDO A
                = new ConfigurationDO(key, "111", modulName, version);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4552);ConfigurationDO B
                = new ConfigurationDO(key, "000", modulName, version);

        __CLR4_4_13gq3gqldd9g14a.R.inc(4553);assertTrue(A.equals(B));
        __CLR4_4_13gq3gqldd9g14a.R.inc(4554);assertTrue(B.equals(A));
    }finally{__CLR4_4_13gq3gqldd9g14a.R.flushNeeded();}}

    @Test
    void isNotEqual() {__CLR4_4_13gq3gqldd9g14a.R.globalSliceStart(getClass().getName(),4555);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1k1hdua3ij();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13gq3gqldd9g14a.R.rethrow($CLV_t2$);}finally{__CLR4_4_13gq3gqldd9g14a.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.ConfigurationDOTest.isNotEqual",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4555,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1k1hdua3ij(){try{__CLR4_4_13gq3gqldd9g14a.R.inc(4555);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4556);LOGGER.log("TEST CASE: isNotEqual", LogLevel.DEBUG);

        __CLR4_4_13gq3gqldd9g14a.R.inc(4557);ConfigurationDO A
                = new ConfigurationDO("AAA", "000", "test", "1.0.1");
        __CLR4_4_13gq3gqldd9g14a.R.inc(4558);ConfigurationDO B
                = new ConfigurationDO("BBB", "001", "test", "1.0.1");
        __CLR4_4_13gq3gqldd9g14a.R.inc(4559);ConfigurationDO C
                = new ConfigurationDO("BBB", "010", "module", "1.0.1");
        __CLR4_4_13gq3gqldd9g14a.R.inc(4560);ConfigurationDO D
                = new ConfigurationDO("BBB", "011", "test", "2.0");

        //KEY
        __CLR4_4_13gq3gqldd9g14a.R.inc(4561);assertFalse(A.equals(B));
        __CLR4_4_13gq3gqldd9g14a.R.inc(4562);assertFalse(B.equals(A));
        //MODULE
        __CLR4_4_13gq3gqldd9g14a.R.inc(4563);assertFalse(B.equals(C));
        //VERION
        __CLR4_4_13gq3gqldd9g14a.R.inc(4564);assertFalse(B.equals(D));
    }finally{__CLR4_4_13gq3gqldd9g14a.R.flushNeeded();}}

    @Test
    void validationEmptyComment() {__CLR4_4_13gq3gqldd9g14a.R.globalSliceStart(getClass().getName(),4565);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_1apnvpu3it();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13gq3gqldd9g14a.R.rethrow($CLV_t2$);}finally{__CLR4_4_13gq3gqldd9g14a.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.ConfigurationDOTest.validationEmptyComment",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4565,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_1apnvpu3it(){try{__CLR4_4_13gq3gqldd9g14a.R.inc(4565);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4566);LOGGER.log("TEST CASE: validationEmptyComment", LogLevel.DEBUG);

        __CLR4_4_13gq3gqldd9g14a.R.inc(4567);ConfigurationDO domainObject
                = new ConfigurationDO(key, value, modulName, version);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4568);domainObject.prePersist();
        __CLR4_4_13gq3gqldd9g14a.R.inc(4569);assertNotNull(domainObject);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4570);assertEquals("", domainObject.getComment());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4571);assertEquals(0, validate.validate(domainObject).size());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4572);assertTrue(validate.validate(domainObject).isEmpty());
    }finally{__CLR4_4_13gq3gqldd9g14a.R.flushNeeded();}}

    @Test
    void validationEmptyValue() {__CLR4_4_13gq3gqldd9g14a.R.globalSliceStart(getClass().getName(),4573);int $CLV_p$=0;java.lang.Throwable $CLV_t$=null;try{__CLR4_4_11vgi783j1();$CLV_p$=1;}catch(java.lang.Throwable $CLV_t2$){if($CLV_p$==0&&$CLV_t$==null){$CLV_t$=$CLV_t2$;}__CLR4_4_13gq3gqldd9g14a.R.rethrow($CLV_t2$);}finally{__CLR4_4_13gq3gqldd9g14a.R.globalSliceEnd(getClass().getName(),"org.europa.together.domain.ConfigurationDOTest.validationEmptyValue",__CLR4_4_1_TEST_NAME_SNIFFER.getTestName(),4573,$CLV_p$,$CLV_t$);}}private void  __CLR4_4_11vgi783j1(){try{__CLR4_4_13gq3gqldd9g14a.R.inc(4573);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4574);LOGGER.log("TEST CASE: validationEmptyValue", LogLevel.DEBUG);

        __CLR4_4_13gq3gqldd9g14a.R.inc(4575);ConfigurationDO domainObject
                = new ConfigurationDO(key, null, modulName, version);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4576);domainObject.prePersist();
        __CLR4_4_13gq3gqldd9g14a.R.inc(4577);assertNotNull(domainObject);
        __CLR4_4_13gq3gqldd9g14a.R.inc(4578);assertNull(domainObject.getValue());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4579);assertEquals(0, validate.validate(domainObject).size());
        __CLR4_4_13gq3gqldd9g14a.R.inc(4580);assertTrue(validate.validate(domainObject).isEmpty());

        __CLR4_4_13gq3gqldd9g14a.R.inc(4581);domainObject.setValue("");
        __CLR4_4_13gq3gqldd9g14a.R.inc(4582);assertEquals("", domainObject.getValue());
    }finally{__CLR4_4_13gq3gqldd9g14a.R.flushNeeded();}}

}
