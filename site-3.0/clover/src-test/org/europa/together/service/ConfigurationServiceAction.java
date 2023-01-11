/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.service;

import com.tngtech.jgiven.Stage;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.ConfigurationDAO;
import org.europa.together.business.Logger;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

/**
 * JGiven Invariants for ConfigurationService Test Scenarios.
 */
@SuppressWarnings("unchecked")
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"classpath:org/europa/together/configuration/spring-dao.xml"})
public class ConfigurationServiceAction extends Stage<ConfigurationServiceAction> {public static class __CLR4_4_13vw3vwl9ujsbiu{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085706123L,8589935092L,5051,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER
            = new LogbackLogger(ConfigurationServiceAction.class);

    @Autowired
    private ConfigurationDAO configurationDAO;

    public ConfigurationServiceAction reset_module_to_default() {try{__CLR4_4_13vw3vwl9ujsbiu.R.inc(5036);
        __CLR4_4_13vw3vwl9ujsbiu.R.inc(5037);try {
            __CLR4_4_13vw3vwl9ujsbiu.R.inc(5038);ConfigurationService configService = new ConfigurationService();
            __CLR4_4_13vw3vwl9ujsbiu.R.inc(5039);configService.resetModuleToDefault("Module_A");

        } catch (Exception ex) {
            __CLR4_4_13vw3vwl9ujsbiu.R.inc(5040);LOGGER.catchException(ex);
        }
        __CLR4_4_13vw3vwl9ujsbiu.R.inc(5041);return self();
    }finally{__CLR4_4_13vw3vwl9ujsbiu.R.flushNeeded();}}

    public ConfigurationServiceAction filter_mandatory_fields_of_configSet() {try{__CLR4_4_13vw3vwl9ujsbiu.R.inc(5042);
        __CLR4_4_13vw3vwl9ujsbiu.R.inc(5043);try {
            __CLR4_4_13vw3vwl9ujsbiu.R.inc(5044);String module = "Module_A";
            __CLR4_4_13vw3vwl9ujsbiu.R.inc(5045);String version = "1.0";
            __CLR4_4_13vw3vwl9ujsbiu.R.inc(5046);String configSet = "Set_1";

            __CLR4_4_13vw3vwl9ujsbiu.R.inc(5047);ConfigurationService configService = new ConfigurationService();
            __CLR4_4_13vw3vwl9ujsbiu.R.inc(5048);assertNotNull(configService.filterMandatoryFieldsOfConfigSet(module, version, configSet));

        } catch (Exception ex) {
            __CLR4_4_13vw3vwl9ujsbiu.R.inc(5049);LOGGER.catchException(ex);
        }
        __CLR4_4_13vw3vwl9ujsbiu.R.inc(5050);return self();
    }finally{__CLR4_4_13vw3vwl9ujsbiu.R.flushNeeded();}}

}
