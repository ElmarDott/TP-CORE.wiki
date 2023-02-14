/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.domain;

import java.util.ArrayList;
import java.util.List;
import jakarta.activation.FileDataSource;
import jakarta.mail.internet.AddressException;
import jakarta.mail.internet.InternetAddress;
import org.europa.together.application.LogbackLogger;
import org.europa.together.business.Logger;
import org.europa.together.utils.Validator;

/**
 * Compose E-Mail.
 */
public class Mail {public static class __CLR4_4_11fi1fildd9g0wk{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,1929,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final Logger LOGGER = new LogbackLogger(Mail.class);

    private String subject;
    private String message;
    private String mimeType;
    private long attachmentSize;
    private List<FileDataSource> attachmentList;
    private List<InternetAddress> recipientList;

    public Mail() {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1854);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1855);mimeType = "plain";
        __CLR4_4_11fi1fildd9g0wk.R.inc(1856);attachmentSize = -1;
        __CLR4_4_11fi1fildd9g0wk.R.inc(1857);attachmentList = new ArrayList<>();
        __CLR4_4_11fi1fildd9g0wk.R.inc(1858);recipientList = new ArrayList<>();
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Add recipients from a List of Strings (E-Mail Address).
     *
     * @param recipients as List.
     * @throws jakarta.mail.internet.AddressException
     */
    public void addRecipientList(final List<String> recipients)
            throws AddressException {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1859);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1860);for (String recipient : recipients) {{
            __CLR4_4_11fi1fildd9g0wk.R.inc(1861);addRecipent(recipient);
        }
    }}finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Add attachments from a list of Strings (resource path).
     *
     * @param attachments as List
     */
    public void addAttachmentList(final List<String> attachments) {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1862);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1863);for (String attachment : attachments) {{
            __CLR4_4_11fi1fildd9g0wk.R.inc(1864);addAttachment(attachment);
        }
    }}finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Return the whole list of attachments - FileDataSource.
     *
     * @return attachments as List
     */
    public List<FileDataSource> getAttachmentList() {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1865);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1866);return List.copyOf(attachmentList);
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Add an attachment to the attachment list. The file size of attachments
     * can be limited. To refer an attachment, set the resource e.g.:
     * picture.png
     *
     * @param resource as String
     * @return true on success
     */
    public boolean addAttachment(final String resource) {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1867);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1868);boolean success = false;
        __CLR4_4_11fi1fildd9g0wk.R.inc(1869);FileDataSource file = new FileDataSource(resource);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1870);if ((((file.getFile().exists())&&(__CLR4_4_11fi1fildd9g0wk.R.iget(1871)!=0|true))||(__CLR4_4_11fi1fildd9g0wk.R.iget(1872)==0&false))) {{
            __CLR4_4_11fi1fildd9g0wk.R.inc(1873);long size = file.getFile().length();
            __CLR4_4_11fi1fildd9g0wk.R.inc(1874);if ((((size > 0)&&(__CLR4_4_11fi1fildd9g0wk.R.iget(1875)!=0|true))||(__CLR4_4_11fi1fildd9g0wk.R.iget(1876)==0&false))) {{
                __CLR4_4_11fi1fildd9g0wk.R.inc(1877);if ((((attachmentSize >= size || attachmentSize == -1)&&(__CLR4_4_11fi1fildd9g0wk.R.iget(1878)!=0|true))||(__CLR4_4_11fi1fildd9g0wk.R.iget(1879)==0&false))) {{
                    __CLR4_4_11fi1fildd9g0wk.R.inc(1880);attachmentList.add(file);
                    __CLR4_4_11fi1fildd9g0wk.R.inc(1881);success = true;
                    __CLR4_4_11fi1fildd9g0wk.R.inc(1882);LOGGER.log(file.getName() + " added. (" + size + ") bytes", LogLevel.DEBUG);
                } }else {{
                    __CLR4_4_11fi1fildd9g0wk.R.inc(1883);long difference = size - attachmentSize;
                    __CLR4_4_11fi1fildd9g0wk.R.inc(1884);LOGGER.log("Filesize is " + difference + " bigger than allowed.",
                            LogLevel.WARN);
                }
            }} }else {{
                __CLR4_4_11fi1fildd9g0wk.R.inc(1885);LOGGER.log("File is empty.", LogLevel.WARN);
            }
        }} }else {{
            __CLR4_4_11fi1fildd9g0wk.R.inc(1886);LOGGER.log("File " + resource + " don't exist.", LogLevel.ERROR);
        }
        }__CLR4_4_11fi1fildd9g0wk.R.inc(1887);return success;
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Reset the attachment list.
     */
    public void clearAttachments() {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1888);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1889);attachmentList.clear();
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Get the whole list of recipients - InternetAdress.
     *
     * @return recipients as List
     */
    public List<InternetAddress> getRecipentList() {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1890);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1891);return List.copyOf(recipientList);
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Add an recipient to the recipient l.The implementation check if the
     * recipient already exist in the list.Also the format of an valid e-mail
     * address will be tested. If an given e-mail address is not valid it will
     * not added to the list.
     *
     * @param recipient as String
     * @return true on success
     * @throws jakarta.mail.internet.AddressException
     */
    public boolean addRecipent(final String recipient)
            throws AddressException {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1892);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1893);boolean success = false;
        __CLR4_4_11fi1fildd9g0wk.R.inc(1894);InternetAddress mailAdress;
        __CLR4_4_11fi1fildd9g0wk.R.inc(1895);if ((((!Validator.validate(recipient, Validator.E_MAIL_ADDRESS))&&(__CLR4_4_11fi1fildd9g0wk.R.iget(1896)!=0|true))||(__CLR4_4_11fi1fildd9g0wk.R.iget(1897)==0&false))) {{
            __CLR4_4_11fi1fildd9g0wk.R.inc(1898);throw new AddressException("[" + recipient + "] is not a valid email Adress.");
        }
        }__CLR4_4_11fi1fildd9g0wk.R.inc(1899);mailAdress = new InternetAddress(recipient);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1900);mailAdress.validate();

        //detect duplicate entries
        __CLR4_4_11fi1fildd9g0wk.R.inc(1901);if ((((recipientList.contains(mailAdress))&&(__CLR4_4_11fi1fildd9g0wk.R.iget(1902)!=0|true))||(__CLR4_4_11fi1fildd9g0wk.R.iget(1903)==0&false))) {{
            __CLR4_4_11fi1fildd9g0wk.R.inc(1904);LOGGER.log("Address " + recipient + " already exist and will be ignored.",
                    LogLevel.WARN);
        } }else {{
            __CLR4_4_11fi1fildd9g0wk.R.inc(1905);recipientList.add(mailAdress);
            __CLR4_4_11fi1fildd9g0wk.R.inc(1906);success = true;
            __CLR4_4_11fi1fildd9g0wk.R.inc(1907);LOGGER.log("Add " + recipient + " to the recipient list.", LogLevel.DEBUG);
        }
        }__CLR4_4_11fi1fildd9g0wk.R.inc(1908);return success;
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Reset the Recipient List.
     */
    public void clearRecipents() {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1909);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1910);recipientList.clear();
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Set the MimeType of a E-Mail to HTML.
     */
    public void setMimeTypeToHTML() {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1911);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1912);mimeType = "html";
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Set the MimeType of an E-Mail to plain text.
     */
    public void setMimeTypeToText() {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1913);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1914);mimeType = "plain";
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Get the MimeTYpe of the E-Mail.
     *
     * @return mimeType as String
     */
    public String getMimeType() {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1915);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1916);return mimeType;
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    //<editor-fold defaultstate="collapsed" desc="Getter & Setter">
    /**
     * Get the subject of a e-mail.
     *
     * @return subject as String
     */
    public String getSubject() {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1917);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1918);return subject;
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Add a subject (topic) to the mail.
     *
     * @param subject as String
     */
    public void setSubject(final String subject) {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1919);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1920);this.subject = subject;
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Get the content of a message.
     *
     * @return content as String
     */
    public String getMessage() {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1921);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1922);return message;
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Add e-mail content from a String.
     *
     * @param message as String
     */
    public void setMessage(final String message) {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1923);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1924);this.message = message;
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Get the limitation for the filesize of attachments. 0 = unlimited.
     *
     * @return attachmentSize as long
     */
    public long getAttachmentSize() {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1925);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1926);return attachmentSize;
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}

    /**
     * Set a limiter to the filesize for attachments. Default = 0, unlimited.
     *
     * @param attachmentSize as long
     */
    public void setAttachmentSize(final long attachmentSize) {try{__CLR4_4_11fi1fildd9g0wk.R.inc(1927);
        __CLR4_4_11fi1fildd9g0wk.R.inc(1928);this.attachmentSize = attachmentSize;
    }finally{__CLR4_4_11fi1fildd9g0wk.R.flushNeeded();}}
    //</editor-fold>
}
