/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.europa.together.business.Logger;
import org.europa.together.business.PropertyReader;
import org.europa.together.domain.LogLevel;
import org.europa.together.exceptions.MisconfigurationException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Repository;

/**
 * Implementation of the Property Reader.
 */
@Repository
public class PropertyFileReader implements PropertyReader {public static class __CLR4_4_1w8w8l9ujsb75{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1667085705729L,8589935092L,1297,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 4L;
    private static final Logger LOGGER = new LogbackLogger(PropertyFileReader.class);

    private Map<String, String> propertyList = new HashMap<>();

    /**
     * Constructor.
     */
    public PropertyFileReader() {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1160);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1161);LOGGER.log("instance class", LogLevel.INFO);
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    @Override
    public boolean addProperty(final String key, final String value) {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1162);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1163);boolean success = false;
        __CLR4_4_1w8w8l9ujsb75.R.inc(1164);try {
            __CLR4_4_1w8w8l9ujsb75.R.inc(1165);this.lookupForPropertyKey(key);
        } catch (Exception ex) {
            __CLR4_4_1w8w8l9ujsb75.R.inc(1166);propertyList.put(key, value);
            __CLR4_4_1w8w8l9ujsb75.R.inc(1167);LOGGER.catchException(ex);
            __CLR4_4_1w8w8l9ujsb75.R.inc(1168);success = true;
        }
        __CLR4_4_1w8w8l9ujsb75.R.inc(1169);return success;
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    @Override
    public boolean addPropertyList(final Map<String, String> resource) {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1170);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1171);boolean success = false;
        __CLR4_4_1w8w8l9ujsb75.R.inc(1172);int sizeOrginalList = propertyList.size();
        __CLR4_4_1w8w8l9ujsb75.R.inc(1173);int sizeNewList = resource.size();
        __CLR4_4_1w8w8l9ujsb75.R.inc(1174);int size = sizeOrginalList + sizeNewList;
        __CLR4_4_1w8w8l9ujsb75.R.inc(1175);propertyList.putAll(resource);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1176);if ((((size > sizeOrginalList)&&(__CLR4_4_1w8w8l9ujsb75.R.iget(1177)!=0|true))||(__CLR4_4_1w8w8l9ujsb75.R.iget(1178)==0&false))) {{
            __CLR4_4_1w8w8l9ujsb75.R.inc(1179);success = true;
            __CLR4_4_1w8w8l9ujsb75.R.inc(1180);LOGGER.log(sizeNewList + " Properties appended.", LogLevel.DEBUG);
        } }else {{
            __CLR4_4_1w8w8l9ujsb75.R.inc(1181);LOGGER.log("Could not append Properties. Size Original List: "
                    + sizeOrginalList + " : Size New List: " + sizeNewList, LogLevel.WARN);
        }
        }__CLR4_4_1w8w8l9ujsb75.R.inc(1182);return success;
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    @Override
    public boolean appendPropertiesFromClasspath(final String resource)
            throws UnsupportedEncodingException, IOException {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1183);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1184);boolean success = false;
        __CLR4_4_1w8w8l9ujsb75.R.inc(1185);ApplicationContext context = new ClassPathXmlApplicationContext();
        __CLR4_4_1w8w8l9ujsb75.R.inc(1186);BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        context.getResource(resource).getInputStream(), "UTF8")
        );
        __CLR4_4_1w8w8l9ujsb75.R.inc(1187);String line;
        __CLR4_4_1w8w8l9ujsb75.R.inc(1188);int count = 1;
        __CLR4_4_1w8w8l9ujsb75.R.inc(1189);while ((line = reader.readLine()) != null) {{
            __CLR4_4_1w8w8l9ujsb75.R.inc(1192);String test = line;
            __CLR4_4_1w8w8l9ujsb75.R.inc(1193);if ((((test.isEmpty() || test.charAt(0) == '#')&&(__CLR4_4_1w8w8l9ujsb75.R.iget(1194)!=0|true))||(__CLR4_4_1w8w8l9ujsb75.R.iget(1195)==0&false))) {{
                __CLR4_4_1w8w8l9ujsb75.R.inc(1196);continue;
            }
            }__CLR4_4_1w8w8l9ujsb75.R.inc(1197);String[] parts = test.split("=");
            __CLR4_4_1w8w8l9ujsb75.R.inc(1198);String key = parts[0];
            __CLR4_4_1w8w8l9ujsb75.R.inc(1199);String value = "";
            __CLR4_4_1w8w8l9ujsb75.R.inc(1200);if ((((parts.length == 2)&&(__CLR4_4_1w8w8l9ujsb75.R.iget(1201)!=0|true))||(__CLR4_4_1w8w8l9ujsb75.R.iget(1202)==0&false))) {{
                __CLR4_4_1w8w8l9ujsb75.R.inc(1203);value = parts[1];
            }
            }__CLR4_4_1w8w8l9ujsb75.R.inc(1204);propertyList.put(key, value);
            __CLR4_4_1w8w8l9ujsb75.R.inc(1205);count++;
        }
        }__CLR4_4_1w8w8l9ujsb75.R.inc(1206);reader.close();
        __CLR4_4_1w8w8l9ujsb75.R.inc(1207);String logMsg = "readPropertyFromClasspath(" + resource + ") "
                + count + " Properties read.";
        __CLR4_4_1w8w8l9ujsb75.R.inc(1208);LOGGER.log(logMsg, LogLevel.DEBUG);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1209);success = true;
        __CLR4_4_1w8w8l9ujsb75.R.inc(1210);this.printPropertyList();
        __CLR4_4_1w8w8l9ujsb75.R.inc(1211);return success;
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    @Override
    public boolean appendPropertiesFromFile(final String resource)
            throws IOException {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1212);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1213);boolean success = false;
        __CLR4_4_1w8w8l9ujsb75.R.inc(1214);Stream<String> stream = Files.lines(Paths.get(resource));
        __CLR4_4_1w8w8l9ujsb75.R.inc(1215);List<String> content = stream
                .filter(line -> !line.startsWith("#"))
                .filter(line -> !line.isEmpty())
                .collect(Collectors.toList());
        __CLR4_4_1w8w8l9ujsb75.R.inc(1216);int count = 1;
        __CLR4_4_1w8w8l9ujsb75.R.inc(1217);for (String entry : content) {{
            __CLR4_4_1w8w8l9ujsb75.R.inc(1218);String[] parts = entry.split("=");
            __CLR4_4_1w8w8l9ujsb75.R.inc(1219);String key = parts[0];
            __CLR4_4_1w8w8l9ujsb75.R.inc(1220);String value = "";
            __CLR4_4_1w8w8l9ujsb75.R.inc(1221);if ((((parts.length == 2)&&(__CLR4_4_1w8w8l9ujsb75.R.iget(1222)!=0|true))||(__CLR4_4_1w8w8l9ujsb75.R.iget(1223)==0&false))) {{
                __CLR4_4_1w8w8l9ujsb75.R.inc(1224);value = parts[1];
            }
            }__CLR4_4_1w8w8l9ujsb75.R.inc(1225);propertyList.put(key, value);
            __CLR4_4_1w8w8l9ujsb75.R.inc(1226);count++;
        }
        }__CLR4_4_1w8w8l9ujsb75.R.inc(1227);String logMsg = "readPropertyFromFile(" + resource + ") "
                + count + " Properties read.";
        __CLR4_4_1w8w8l9ujsb75.R.inc(1228);LOGGER.log(logMsg, LogLevel.DEBUG);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1229);success = true;
        __CLR4_4_1w8w8l9ujsb75.R.inc(1230);this.printPropertyList();
        __CLR4_4_1w8w8l9ujsb75.R.inc(1231);return success;
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    @Override
    public boolean clear() {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1232);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1233);boolean success = false;
        __CLR4_4_1w8w8l9ujsb75.R.inc(1234);if ((((propertyList.isEmpty())&&(__CLR4_4_1w8w8l9ujsb75.R.iget(1235)!=0|true))||(__CLR4_4_1w8w8l9ujsb75.R.iget(1236)==0&false))) {{
            __CLR4_4_1w8w8l9ujsb75.R.inc(1237);LOGGER.log("PropertyList is EMPTY, nothing to remove.", LogLevel.WARN);
        } }else {{
            __CLR4_4_1w8w8l9ujsb75.R.inc(1238);propertyList.clear();
            __CLR4_4_1w8w8l9ujsb75.R.inc(1239);success = true;
            __CLR4_4_1w8w8l9ujsb75.R.inc(1240);LOGGER.log("PropertyList cleaned.", LogLevel.TRACE);
        }
        }__CLR4_4_1w8w8l9ujsb75.R.inc(1241);return success;
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    @Override
    public boolean removeProperty(final String key) {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1242);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1243);boolean success = false;
        __CLR4_4_1w8w8l9ujsb75.R.inc(1244);try {
            __CLR4_4_1w8w8l9ujsb75.R.inc(1245);this.lookupForPropertyKey(key);
            __CLR4_4_1w8w8l9ujsb75.R.inc(1246);propertyList.remove(key);
            __CLR4_4_1w8w8l9ujsb75.R.inc(1247);success = true;
            __CLR4_4_1w8w8l9ujsb75.R.inc(1248);LOGGER.log(key + " successful removed.", LogLevel.DEBUG);
        } catch (Exception ex) {
            __CLR4_4_1w8w8l9ujsb75.R.inc(1249);LOGGER.catchException(ex);
        }
        __CLR4_4_1w8w8l9ujsb75.R.inc(1250);return success;
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    @Override
    public boolean updateProperty(final String key, final String value) {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1251);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1252);try {
            __CLR4_4_1w8w8l9ujsb75.R.inc(1253);this.lookupForPropertyKey(key);
            __CLR4_4_1w8w8l9ujsb75.R.inc(1254);propertyList.put(key, value);
            __CLR4_4_1w8w8l9ujsb75.R.inc(1255);LOGGER.log("Entry " + key + " will be updated.", LogLevel.INFO);
        } catch (Exception ex) {
            __CLR4_4_1w8w8l9ujsb75.R.inc(1256);LOGGER.catchException(ex);
            __CLR4_4_1w8w8l9ujsb75.R.inc(1257);propertyList.put(key, value);
        }
        __CLR4_4_1w8w8l9ujsb75.R.inc(1258);return true;
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    @Override
    public int count() {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1259);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1260);return propertyList.size();
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    @Override
    public Boolean getPropertyAsBoolean(final String key)
            throws MisconfigurationException {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1261);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1262);this.lookupForPropertyKey(key);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1263);if ((((propertyList.get(key).matches("true|false|TRUE|FALSE|0"))&&(__CLR4_4_1w8w8l9ujsb75.R.iget(1264)!=0|true))||(__CLR4_4_1w8w8l9ujsb75.R.iget(1265)==0&false))) {{
            __CLR4_4_1w8w8l9ujsb75.R.inc(1266);return Boolean.parseBoolean(propertyList.get(key));
        } }else {__CLR4_4_1w8w8l9ujsb75.R.inc(1267);if ((((propertyList.get(key).equals("1"))&&(__CLR4_4_1w8w8l9ujsb75.R.iget(1268)!=0|true))||(__CLR4_4_1w8w8l9ujsb75.R.iget(1269)==0&false))) {{
            __CLR4_4_1w8w8l9ujsb75.R.inc(1270);return true;
        } }else {{
            __CLR4_4_1w8w8l9ujsb75.R.inc(1271);throw new MisconfigurationException(key + " is not a Boolean value. ("
                    + propertyList.get(key) + ")");
        }
    }}}finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    @Override
    public Double getPropertyAsDouble(final String key)
            throws MisconfigurationException {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1272);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1273);this.lookupForPropertyKey(key);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1274);return Double.parseDouble(propertyList.get(key));
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    @Override
    public Float getPropertyAsFloat(final String key)
            throws MisconfigurationException {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1275);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1276);this.lookupForPropertyKey(key);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1277);return Float.parseFloat(propertyList.get(key));
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    @Override
    public Integer getPropertyAsInt(final String key)
            throws MisconfigurationException {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1278);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1279);this.lookupForPropertyKey(key);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1280);return Integer.parseInt(propertyList.get(key));
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    @Override
    public String getPropertyAsString(final String key)
            throws MisconfigurationException {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1281);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1282);this.lookupForPropertyKey(key);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1283);return propertyList.get(key);
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    @Override
    public Map<String, String> getPropertyList() {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1284);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1285);return Map.copyOf(propertyList);
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    private void printPropertyList() {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1286);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1287);LOGGER.log(propertyList.toString(), LogLevel.TRACE);
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}

    private boolean lookupForPropertyKey(final String key)
            throws MisconfigurationException {try{__CLR4_4_1w8w8l9ujsb75.R.inc(1288);
        __CLR4_4_1w8w8l9ujsb75.R.inc(1289);boolean success = false;
        __CLR4_4_1w8w8l9ujsb75.R.inc(1290);if ((((propertyList.containsKey(key))&&(__CLR4_4_1w8w8l9ujsb75.R.iget(1291)!=0|true))||(__CLR4_4_1w8w8l9ujsb75.R.iget(1292)==0&false))) {{
            __CLR4_4_1w8w8l9ujsb75.R.inc(1293);success = true;
        } }else {{
            __CLR4_4_1w8w8l9ujsb75.R.inc(1294);LOGGER.log("Property Entry " + key + " don't exist.", LogLevel.WARN);
            __CLR4_4_1w8w8l9ujsb75.R.inc(1295);throw new MisconfigurationException(
                    "Configuration entry in property file not found.");
        }
        }__CLR4_4_1w8w8l9ujsb75.R.inc(1296);return success;
    }finally{__CLR4_4_1w8w8l9ujsb75.R.flushNeeded();}}
}
