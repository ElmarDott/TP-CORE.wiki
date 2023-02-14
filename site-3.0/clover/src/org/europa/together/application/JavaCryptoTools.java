/* $$ This file has been instrumented by Clover 4.4.1#2019101123313948 $$ */package org.europa.together.application;

import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Security;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.europa.together.business.CryptoTools;
import org.europa.together.business.Logger;
import org.europa.together.domain.CipherAlgorithm;
import org.europa.together.domain.HashAlgorithm;
import org.europa.together.domain.LogLevel;
import org.europa.together.utils.Constraints;
import org.europa.together.utils.StringUtils;
import org.springframework.stereotype.Repository;

/**
 * Implementation of Java cryptography.
 */
@Repository
public class JavaCryptoTools implements CryptoTools, Serializable {public static class __CLR4_4_1gxgxldd9g0qx{public static com_atlassian_clover.CoverageRecorder R;public static com_atlassian_clover.CloverProfile[] profiles = { };@java.lang.SuppressWarnings("unchecked") public static <I, T extends I> I lambdaInc(final int i,final T l,final int si){java.lang.reflect.InvocationHandler h=new java.lang.reflect.InvocationHandler(){public java.lang.Object invoke(java.lang.Object p,java.lang.reflect.Method m,java.lang.Object[] a) throws Throwable{R.inc(i);R.inc(si);try{return m.invoke(l,a);}catch(java.lang.reflect.InvocationTargetException e){throw e.getCause()!=null?e.getCause():new RuntimeException("Clover failed to invoke instrumented lambda",e);}}};return (I)java.lang.reflect.Proxy.newProxyInstance(l.getClass().getClassLoader(),l.getClass().getInterfaces(),h);}static{com_atlassian_clover.CoverageRecorder _R=null;try{com_atlassian_clover.CloverVersionInfo.An_old_version_of_clover_is_on_your_compilation_classpath___Please_remove___Required_version_is___4_4_1();if(2019101123313948L!=com_atlassian_clover.CloverVersionInfo.getBuildStamp()){com_atlassian_clover.Clover.l("[CLOVER] WARNING: The Clover version used in instrumentation does not match the runtime version. You need to run instrumented classes against the same version of Clover that you instrumented with.");com_atlassian_clover.Clover.l("[CLOVER] WARNING: Instr=4.4.1#2019101123313948,Runtime="+com_atlassian_clover.CloverVersionInfo.getReleaseNum()+"#"+com_atlassian_clover.CloverVersionInfo.getBuildStamp());}R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getNullRecorder();_R=com_atlassian_clover.Clover.getRecorder("\u002f\u006d\u0065\u0064\u0069\u0061\u002f\u0076\u0065\u0072\u0061\u0063\u0072\u0079\u0070\u0074\u0031\u002f\u0077\u006f\u0072\u006b\u0073\u0070\u0061\u0063\u0065\u002f\u0074\u006f\u0067\u0065\u0074\u0068\u0065\u0072\u0050\u006c\u0061\u0074\u0066\u006f\u0072\u006d\u002f\u006d\u006f\u0064\u0075\u006c\u0065\u0073\u002f\u0063\u006f\u0072\u0065\u002f\u0074\u0061\u0072\u0067\u0065\u0074\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002f\u0063\u006c\u006f\u0076\u0065\u0072\u002e\u0064\u0062",1674747540520L,8589935092L,675,profiles,new java.lang.String[]{"clover.distributed.coverage",null});}catch(java.lang.SecurityException e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because it has insufficient security privileges. Please consult the Clover documentation on the security policy file changes required. ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.NoClassDefFoundError e){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised. Are you sure you have Clover in the runtime classpath? ("+e.getClass()+":"+e.getMessage()+")");}catch(java.lang.Throwable t){java.lang.System.err.println("[CLOVER] FATAL ERROR: Clover could not be initialised because of an unexpected error. ("+t.getClass()+":"+t.getMessage()+")");}R=_R;}}public static final com_atlassian_clover.TestNameSniffer __CLR4_4_1_TEST_NAME_SNIFFER=com_atlassian_clover.TestNameSniffer.NULL_INSTANCE;

    private static final long serialVersionUID = 14L;
    private static final Logger LOGGER = new LogbackLogger(JavaCryptoTools.class);

    /**
     * Constructor.
     */
    public JavaCryptoTools() {try{__CLR4_4_1gxgxldd9g0qx.R.inc(609);
        __CLR4_4_1gxgxldd9g0qx.R.inc(610);Security.setProperty("crypto.policy", "unlimited");
        __CLR4_4_1gxgxldd9g0qx.R.inc(611);LOGGER.log("instance class", LogLevel.INFO);
    }finally{__CLR4_4_1gxgxldd9g0qx.R.flushNeeded();}}

    @Override
    public String calculateHash(final String plainText,
            final HashAlgorithm algorithm) {try{__CLR4_4_1gxgxldd9g0qx.R.inc(612);
        __CLR4_4_1gxgxldd9g0qx.R.inc(613);String hash = null;
        __CLR4_4_1gxgxldd9g0qx.R.inc(614);try {
            __CLR4_4_1gxgxldd9g0qx.R.inc(615);MessageDigest md = MessageDigest.getInstance(algorithm.toString());
            __CLR4_4_1gxgxldd9g0qx.R.inc(616);md.reset();
            __CLR4_4_1gxgxldd9g0qx.R.inc(617);hash = StringUtils.byteToString(md.digest(plainText.getBytes("UTF-8")));
            __CLR4_4_1gxgxldd9g0qx.R.inc(618);String msg = "Utils.calculateHash(" + algorithm.toString() + ")"
                    + " plaintext: " + plainText + " hash: " + hash;
            __CLR4_4_1gxgxldd9g0qx.R.inc(619);LOGGER.log(msg, LogLevel.DEBUG);
        } catch (Exception ex) {
            __CLR4_4_1gxgxldd9g0qx.R.inc(620);LOGGER.catchException(ex);
        }
        __CLR4_4_1gxgxldd9g0qx.R.inc(621);return hash;
    }finally{__CLR4_4_1gxgxldd9g0qx.R.flushNeeded();}}

    @Override
    public int getMaxKeySize(final CipherAlgorithm cipher)
            throws NoSuchAlgorithmException {try{__CLR4_4_1gxgxldd9g0qx.R.inc(622);
        __CLR4_4_1gxgxldd9g0qx.R.inc(623);return javax.crypto.Cipher.getMaxAllowedKeyLength(cipher.toString());
    }finally{__CLR4_4_1gxgxldd9g0qx.R.flushNeeded();}}

    @Override
    public KeyPair generateCipherKeyPair(final CipherAlgorithm cipher) {try{__CLR4_4_1gxgxldd9g0qx.R.inc(624);
        __CLR4_4_1gxgxldd9g0qx.R.inc(625);KeyPair pair = null;
        __CLR4_4_1gxgxldd9g0qx.R.inc(626);try {
            __CLR4_4_1gxgxldd9g0qx.R.inc(627);int lenght = Constraints.INT_4096;
            __CLR4_4_1gxgxldd9g0qx.R.inc(628);KeyPairGenerator keyring = KeyPairGenerator.getInstance(cipher.toString());
            __CLR4_4_1gxgxldd9g0qx.R.inc(629);keyring.initialize(lenght, new SecureRandom());
            __CLR4_4_1gxgxldd9g0qx.R.inc(630);pair = keyring.generateKeyPair();
        } catch (Exception ex) {
            __CLR4_4_1gxgxldd9g0qx.R.inc(631);LOGGER.catchException(ex);
        }
        __CLR4_4_1gxgxldd9g0qx.R.inc(632);return pair;
    }finally{__CLR4_4_1gxgxldd9g0qx.R.flushNeeded();}}

    @Override
    public void saveKeyPairToFile(final String path, final KeyPair keyRing) {try{__CLR4_4_1gxgxldd9g0qx.R.inc(633);
        //FALLBACK
        __CLR4_4_1gxgxldd9g0qx.R.inc(634);String destination = Constraints.SYSTEM_USER_HOME_DIR;
        __CLR4_4_1gxgxldd9g0qx.R.inc(635);if ((((!StringUtils.isEmpty(path))&&(__CLR4_4_1gxgxldd9g0qx.R.iget(636)!=0|true))||(__CLR4_4_1gxgxldd9g0qx.R.iget(637)==0&false))) {{
            __CLR4_4_1gxgxldd9g0qx.R.inc(638);destination = path;
        }
        }__CLR4_4_1gxgxldd9g0qx.R.inc(639);OutputStream privateFile = null;
        __CLR4_4_1gxgxldd9g0qx.R.inc(640);OutputStream publicFile = null;
        __CLR4_4_1gxgxldd9g0qx.R.inc(641);try {
            __CLR4_4_1gxgxldd9g0qx.R.inc(642);byte[] publicKey = keyRing.getPublic().getEncoded();
            __CLR4_4_1gxgxldd9g0qx.R.inc(643);byte[] privateKey = keyRing.getPrivate().getEncoded();
            __CLR4_4_1gxgxldd9g0qx.R.inc(644);String privateCipher = keyRing.getPrivate().getAlgorithm();
            __CLR4_4_1gxgxldd9g0qx.R.inc(645);privateFile = new FileOutputStream(destination + "/"
                    + privateCipher + ".key");
            __CLR4_4_1gxgxldd9g0qx.R.inc(646);privateFile.write(privateKey);
            __CLR4_4_1gxgxldd9g0qx.R.inc(647);privateFile.close();
            __CLR4_4_1gxgxldd9g0qx.R.inc(648);LOGGER.log("Private Key stored in PKCS#8 format.", LogLevel.DEBUG);
            __CLR4_4_1gxgxldd9g0qx.R.inc(649);String publicCipher = keyRing.getPublic().getAlgorithm();
            __CLR4_4_1gxgxldd9g0qx.R.inc(650);publicFile = new FileOutputStream(destination + "/"
                    + publicCipher + ".pub");
            __CLR4_4_1gxgxldd9g0qx.R.inc(651);publicFile.write(publicKey);
            __CLR4_4_1gxgxldd9g0qx.R.inc(652);publicFile.close();
            __CLR4_4_1gxgxldd9g0qx.R.inc(653);LOGGER.log("Public Kex stored in X.509 format.", LogLevel.DEBUG);
        } catch (Exception ex) {
            __CLR4_4_1gxgxldd9g0qx.R.inc(654);LOGGER.catchException(ex);
        }
    }finally{__CLR4_4_1gxgxldd9g0qx.R.flushNeeded();}}

    @Override
    public PrivateKey loadPrivateKeyFile(final String keyFile, final CipherAlgorithm algorithm) {try{__CLR4_4_1gxgxldd9g0qx.R.inc(655);
        __CLR4_4_1gxgxldd9g0qx.R.inc(656);PrivateKey key = null;
        __CLR4_4_1gxgxldd9g0qx.R.inc(657);try {
            __CLR4_4_1gxgxldd9g0qx.R.inc(658);Path path = Paths.get(keyFile);
            __CLR4_4_1gxgxldd9g0qx.R.inc(659);byte[] bytes = Files.readAllBytes(path);
            __CLR4_4_1gxgxldd9g0qx.R.inc(660);PKCS8EncodedKeySpec ks = new PKCS8EncodedKeySpec(bytes);
            __CLR4_4_1gxgxldd9g0qx.R.inc(661);KeyFactory kf = KeyFactory.getInstance(algorithm.toString());
            __CLR4_4_1gxgxldd9g0qx.R.inc(662);key = kf.generatePrivate(ks);
        } catch (Exception ex) {
            __CLR4_4_1gxgxldd9g0qx.R.inc(663);LOGGER.catchException(ex);
        }
        __CLR4_4_1gxgxldd9g0qx.R.inc(664);return key;
    }finally{__CLR4_4_1gxgxldd9g0qx.R.flushNeeded();}}

    @Override
    public PublicKey loadPublicKeyFile(final String keyFile, final CipherAlgorithm algorithm) {try{__CLR4_4_1gxgxldd9g0qx.R.inc(665);
        __CLR4_4_1gxgxldd9g0qx.R.inc(666);PublicKey key = null;
        __CLR4_4_1gxgxldd9g0qx.R.inc(667);try {
            __CLR4_4_1gxgxldd9g0qx.R.inc(668);Path path = Paths.get(keyFile);
            __CLR4_4_1gxgxldd9g0qx.R.inc(669);byte[] bytes = Files.readAllBytes(path);
            __CLR4_4_1gxgxldd9g0qx.R.inc(670);X509EncodedKeySpec ks = new X509EncodedKeySpec(bytes);
            __CLR4_4_1gxgxldd9g0qx.R.inc(671);KeyFactory kf = KeyFactory.getInstance(algorithm.toString());
            __CLR4_4_1gxgxldd9g0qx.R.inc(672);key = kf.generatePublic(ks);
        } catch (Exception ex) {
            __CLR4_4_1gxgxldd9g0qx.R.inc(673);LOGGER.catchException(ex);
        }
        __CLR4_4_1gxgxldd9g0qx.R.inc(674);return key;
    }finally{__CLR4_4_1gxgxldd9g0qx.R.flushNeeded();}}
}
