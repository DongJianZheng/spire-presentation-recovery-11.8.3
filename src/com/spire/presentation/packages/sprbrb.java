package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;

public final class sprbrb extends Provider implements sprr {
   private static final String[] spr_uFE3B_;
   private static final String[] spr_u203B_;
   private static final String spr_u00A7_ = "org.bouncycastle.jcajce.provider.symmetric.";
   private static final String[] spr_u2046_;
   private static String spr_u2122_ = "BouncyCastle Security Provider v1.51";
   public static final String spr_u2021_ = "BC";
   private static final String[] spr_u2022_;
   private static final String spr_u00AE_ = "org.bouncycastle.jcajce.provider.asymmetric.";
   public static final sprwc spr_u00A9_ = new sprupb();
   private static final Map spr_u2019_ = new HashMap();
   private static final String[] spr_u00B6_;
   private static final String[] spr_u201C_;
   private static final String spr_u2018_ = "org.bouncycastle.jcajce.provider.keystore.";
   private static final String spr_u2020_ = "org.bouncycastle.jcajce.provider.digest.";
   private static final String[] spr_u2031_;

   @Override
   public void spr_u246B_/* $VF was: spr⑫ */(String s, Object object) {
      synchronized (spr_u00A9_) {
         ((sprupb)spr_u00A9_).spr_u246B_/* $VF was: spr⑫ */(s, object);
      }
   }

   public static PublicKey spr_u322E__u20DE__u2046_/* $VF was: spr㈮⃞⁆ */(sprdce sprdce) throws IOException {
      sprj sprj;
      return (sprj = (sprj)spr_u2019_.get(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */())) == null ? null : sprj.spr_u233B_/* $VF was: spr⌻ */(sprdce);
   }

   @Override
   public void spr_u232E_/* $VF was: spr⌮ */(String s, String s1) {
      if (this.containsKey(s)) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("<G(^1Q9F=\u0012(@7D1V=@xY=Kx\u001a"))
               .append(s)
               .append(sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b}D2W3F"))
               .toString()
         );
      }

      this.put(s, s1);
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u001aw\bp\u0013v\u001e\u0000");
      astring[1] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u001fg\ri\u001eql\u0010");
      spr_u2031_ = astring;
      astring = new String[1];
      flag = true;
      astring[0] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("a1B\u0010S+Z");
      spr_u2046_ = astring;
      astring = new String[32];
      flag = true;
      astring[0] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u0018q");
      astring[1] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019`\u001b\u0006");
      astring[2] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fN2U;K.J");
      astring[3] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bS5W4^1S");
      astring[4] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u001cq\t\u0017");
      astring[5] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0019a\f\u0004");
      astring[6] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eJ<a5C");
      astring[7] = "DES";
      astring[8] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cw\u000bW<W");
      astring[9] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0012q\t\u0010e\u0013i\u0015");
      astring[10] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("u*S1\\.\u0003");
      astring[11] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aP<K3\u0013o\u001a");
      astring[12] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u001b\u0003j\n");
      astring[13] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u001e\u0010h\u0014");
      astring[14] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011v\u001ds");
      astring[15] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("l2G6G2L");
      astring[16] = "RC2";
      astring[17] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u001b\u0007");
      astring[18] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u001e\u0014");
      astring[19] = "Rijndael";
      astring[20] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("a9^+Sj\u0002");
      astring[21] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eg\u0018f");
      astring[22] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("a=@(W6F");
      astring[23] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("q5C>C1\u0010");
      astring[24] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bY1B2S;Y");
      astring[25] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0018c");
      astring[26] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("f/]>[+Z");
      astring[27] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("v5P8G;K.J");
      astring[28] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u007f\bq");
      astring[29] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bo\ra\u0016q\u001c\u0011");
      astring[30] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000f\u001ds");
      astring[31] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005q<N.Co\u0012");
      spr_u2022_ = astring;
      astring = new String[2];
      flag = true;
      astring[0] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0007h\u000b");
      astring[1] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0018q");
      spr_u201C_ = astring;
      astring = new String[8];
      flag = true;
      astring[0] = "DSA";
      astring[1] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cz");
      astring[2] = "EC";
      astring[3] = "RSA";
      astring[4] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001am\u000ev");
      astring[5] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dq\u001f}\u000bf");
      astring[6] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("g1e<O<N");
      astring[7] = "DSTU4145";
      spr_uFE3B_ = astring;
      astring = new String[18];
      flag = true;
      astring[0] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f}\u000bfk\u0006i\u0003");
      astring[1] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0019\u0010");
      astring[2] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u001c\u0006");
      astring[3] = "MD5";
      astring[4] = "SHA1";
      astring[5] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u0014r\u0018o\u0019\u0013o\u001a");
      astring[6] = "RIPEMD160";
      astring[7] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u0011b\u001d\u007f\u001c\u0000m\u0004");
      astring[8] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u0014r\u0018o\u0019\u0011o\u0012");
      astring[9] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bz\u0019\u0000j\u0006");
      astring[10] = "SHA256";
      astring[11] = "SHA384";
      astring[12] = "SHA512";
      astring[13] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ej\u001c\u0011");
      astring[14] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("a3W1\\");
      astring[15] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0010\u0011");
      astring[16] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("f1U=@");
      astring[17] = sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("u5K/N-M2N");
      spr_u00B6_ = astring;
      astring = new String[2];
      flag = true;
      astring[0] = "BC";
      astring[1] = sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\by\u001bai\u0000");
      spr_u203B_ = astring;
   }

   @Override
   public boolean spr_u233E_/* $VF was: spr⌾ */(String s, String s1) {
      return this.containsKey(s + "." + s1)
         || this.containsKey(
            new StringBuilder().insert(0, sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cN:\f\u001cN4C.\f")).append(s).append(".").append(s1).toString()
         );
   }

   public sprbrb() {
      super("BC", 1.51, spr_u2122_);
      AccessController.doPrivileged(new sprokb(this));
   }

   @Override
   public void spr_u2501_/* $VF was: spr━ */(sprtzd sprtzd, sprj sprj) {
      spr_u2019_.put(sprtzd, sprj);
   }

   public static PrivateKey spr_u2018__u2046_/* $VF was: spr‘⁆ */(sprmke sprmke) throws IOException {
      sprj sprj;
      return (sprj = (sprj)spr_u2019_.get(sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())) == null ? null : sprj.spr_u2328_/* $VF was: spr⌨ */(sprmke);
   }


    public static void spr_u2339__u2031_(com.spire.presentation.packages.sprbrb arg0) {
      arg0.spr_u2527__u2046_();
      return;
   }

   private void spr_u2527__u2046_() {
      java.lang.String recoveredValue0 = "\u0000\u0007h\u000b\u000bF7@=\u001c\u001bw\nf\u0011t\u0011q\u0019f\u001d\u001d\u001b}\u0014~\u001dq\f{\u0017|";
      java.lang.String recoveredValue1 = "org.bouncycastle.jcajce.provider.keystore.";
      java.lang.String recoveredValue2 = "org.bouncycastle.jcajce.provider.asymmetric.";
      java.lang.String recoveredValue3 = "org.bouncycastle.jcajce.provider.asymmetric.";
      java.lang.String recoveredValue4 = "org.bouncycastle.jcajce.provider.symmetric.";
      java.lang.String recoveredValue5 = "org.bouncycastle.jcajce.provider.symmetric.";
      java.lang.String recoveredValue6 = "org.bouncycastle.jcajce.provider.digest.";
      java.lang.String[] recoveredValue7 = com.spire.presentation.packages.sprbrb.spr_u00B6_;
      this.spr_u3020__u2046_((java.lang.String)(recoveredValue6), (java.lang.String[])(recoveredValue7));
      java.lang.String[] recoveredValue8 = com.spire.presentation.packages.sprbrb.spr_u2031_;
      this.spr_u3020__u2046_((java.lang.String)(recoveredValue5), (java.lang.String[])(recoveredValue8));
      java.lang.String[] recoveredValue9 = com.spire.presentation.packages.sprbrb.spr_u2046_;
      this.spr_u3020__u2046_((java.lang.String)(recoveredValue5), (java.lang.String[])(recoveredValue9));
      java.lang.String[] recoveredValue10 = com.spire.presentation.packages.sprbrb.spr_u2022_;
      this.spr_u3020__u2046_((java.lang.String)(recoveredValue4), (java.lang.String[])(recoveredValue10));
      java.lang.String[] recoveredValue11 = com.spire.presentation.packages.sprbrb.spr_u201C_;
      this.spr_u3020__u2046_((java.lang.String)(recoveredValue3), (java.lang.String[])(recoveredValue11));
      java.lang.String[] recoveredValue12 = com.spire.presentation.packages.sprbrb.spr_uFE3B_;
      this.spr_u3020__u2046_((java.lang.String)(recoveredValue2), (java.lang.String[])(recoveredValue12));
      java.lang.String[] recoveredValue13 = com.spire.presentation.packages.sprbrb.spr_u203B_;
      this.spr_u3020__u2046_((java.lang.String)(recoveredValue1), (java.lang.String[])(recoveredValue13));
      java.lang.String recoveredValue14 = com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.String recoveredValue15 = "com.spire.presentation.packages.sprijb";
      java.lang.Object recoveredValue16 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue14), (java.lang.Object)(recoveredValue15));
      java.lang.String recoveredValue17 = "zh\u0012dq)M/Gsc\tv\u000fk\u001fw\tg\u001eg\u000fv\u0014d\u0014a\u001cv\u0018\r\u001em\u0011n\u0018a\tk\u0012l";
      java.lang.String recoveredValue18 = com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
      java.lang.String recoveredValue19 = "com.spire.presentation.packages.sprplb";
      java.lang.Object recoveredValue20 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue18), (java.lang.Object)(recoveredValue19));
      java.lang.String recoveredValue21 = "\u0000\u0007h\u000b\u000bF7@=\u001c\u001b`\u0014\u001d\u001b}\u0014~\u001dq\f{\u0017|";
      java.lang.String recoveredValue22 = com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
      java.lang.String recoveredValue23 = "com.spire.presentation.packages.sprpkb";
      java.lang.Object recoveredValue24 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue22), (java.lang.Object)(recoveredValue23));
      java.lang.String recoveredValue25 = "\u0005\u0017m\u001b\u000eV2P8\f\u001eg\u000fv\u0014d\u0014a\u001cv\u0018r\u001ck\u000f\r\u001em\u0011n\u0018a\tk\u0012l";
      java.lang.String recoveredValue26 = com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(recoveredValue25));
      java.lang.String recoveredValue27 = "com.spire.presentation.packages.sprtqb";
      java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue26), (java.lang.Object)(recoveredValue27));
      java.lang.String recoveredValue29 = "\u0000\u0007h\u000b\u000bF7@=\u001c\u001bw\nf\u0011t\u0011q\u0019f\u001d\u001d\u0014v\u0019b";
      java.lang.String recoveredValue30 = com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(recoveredValue29));
      java.lang.String recoveredValue31 = "com.spire.presentation.packages.sprhpb";
      java.lang.Object recoveredValue32 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue30), (java.lang.Object)(recoveredValue31));
      java.lang.String recoveredValue33 = "\u0005\u0017m\u001b\u000eV2P8\f\u001ep\u0011\r\u0011f\u001cr";
      java.lang.String recoveredValue34 = com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(recoveredValue33));
      java.lang.String recoveredValue35 = "com.spire.presentation.packages.sprypb";
      java.lang.Object recoveredValue36 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue34), (java.lang.Object)(recoveredValue35));
      java.lang.String recoveredValue37 = "jm\u0002aa,]*Wvs\ff\n{\u001ag\fw\u001bw\nf\u0011t\u0011q\u0019f\u001d\u001d\u0014v\u0019b";
      java.lang.String recoveredValue38 = com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(recoveredValue37));
      java.lang.String recoveredValue39 = "com.spire.presentation.packages.spryob";
      java.lang.Object recoveredValue40 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue38), (java.lang.Object)(recoveredValue39));
      java.lang.String recoveredValue41 = "\u0005\u0017m\u001b\u000eV2P8\f\u001eg\u000fv\u0014d\u0014a\u001cv\u0018r\u001ck\u000f\r\u0011f\u001cr";
      java.lang.String recoveredValue42 = com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(recoveredValue41));
      java.lang.String recoveredValue43 = "com.spire.presentation.packages.sprbjb";
      java.lang.Object recoveredValue44 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue42), (java.lang.Object)(recoveredValue43));
      java.lang.String recoveredValue45 = "\u0000\u0007h\u000b\u000bF*W9_\bS*A=@vq\u001d`\f{\u001e{\u001bs\fw";
      java.lang.String recoveredValue46 = com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(recoveredValue45));
      java.lang.String recoveredValue47 = "com.spire.presentation.packages.sprjtb";
      java.lang.Object recoveredValue48 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue46), (java.lang.Object)(recoveredValue47));
      java.lang.String recoveredValue49 = "zh\u0012dq)P8C0r<P.G/\f\u001cv\tp\u0014`\bv\u0018a\u0018p\tk\u001bk\u001ec\tg";
      java.lang.String recoveredValue50 = com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(recoveredValue49));
      java.lang.String recoveredValue51 = "com.spire.presentation.packages.sprtkb";
      java.lang.Object recoveredValue52 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue50), (java.lang.Object)(recoveredValue51));
      java.lang.String recoveredValue53 = "\u0000\u0007h\u000b\u000bF*W9_\bS*A=@vq\n~";
      java.lang.String recoveredValue54 = com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(recoveredValue53));
      java.lang.String recoveredValue55 = "com.spire.presentation.packages.sprvlb";
      java.lang.Object recoveredValue56 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue54), (java.lang.Object)(recoveredValue55));
      java.lang.String recoveredValue57 = "\u0005\u0017m\u001b\u000eV/G<O\rC/Q8Psa\u0018p\tk\u001bk\u001ec\tg\rc\u0014p";
      java.lang.String recoveredValue58 = com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(recoveredValue57));
      java.lang.String recoveredValue59 = "com.spire.presentation.packages.sprrjb";
      java.lang.Object recoveredValue60 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue58), (java.lang.Object)(recoveredValue59));
      java.lang.String recoveredValue61 = "q1B0W*\u001c\u001a`\u0017y\u001d|\bp\u001de\u0011f\u0010\u007f\u001c\u0007\u0019|\u001cv\u001da";
      java.lang.String recoveredValue62 = com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(recoveredValue61));
      java.lang.String recoveredValue63 = "com.spire.presentation.packages.spryqb";
      java.lang.Object recoveredValue64 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue62), (java.lang.Object)(recoveredValue63));
      java.lang.String recoveredValue65 = "\u001eK-J8Ps`\u000fm\u0016g\u0013r\u001fg\nk\tj\u000ej\u001c\u0013\u001cl\u0019f\u0018q";
      java.lang.String recoveredValue66 = com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(recoveredValue65));
      java.lang.String recoveredValue67 = "com.spire.presentation.packages.sprqmb";
      java.lang.Object recoveredValue68 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue66), (java.lang.Object)(recoveredValue67));
      java.lang.String recoveredValue69 = "\u001b[(Z=@v}\u0014v\bp\u001de\u0011f\u0010a\u0010s\u0019|\u001cf\u000f}\u001e{\u000bzuq\u001aq";
      java.lang.String recoveredValue70 = com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(recoveredValue69));
      java.lang.String recoveredValue71 = "com.spire.presentation.packages.sprjrb";
      java.lang.Object recoveredValue72 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue70), (java.lang.Object)(recoveredValue71));
      java.lang.String recoveredValue73 = "a8P)r<V5t<N4F<V2Psp\u001ban\u0010e\u0013";
      java.lang.String recoveredValue74 = com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(recoveredValue73));
      java.lang.String recoveredValue75 = "com.spire.presentation.packages.sprcqb";
      java.lang.Object recoveredValue76 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue74), (java.lang.Object)(recoveredValue75));
      java.lang.String recoveredValue77 = "q=@,b9F0p-[4V=@v`\u001eqk\u0000`\u0003";
      java.lang.String recoveredValue78 = com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(recoveredValue77));
      java.lang.String recoveredValue79 = "com.spire.presentation.packages.sprpqb";
      java.lang.Object recoveredValue80 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue78), (java.lang.Object)(recoveredValue79));
      java.lang.String recoveredValue81 = "a8P)r<V5t<N4F<V2Psp\u001ban\u0010e\u0012";
      java.lang.String recoveredValue82 = com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(recoveredValue81));
      java.lang.String recoveredValue83 = "com.spire.presentation.packages.sprsrb";
      java.lang.Object recoveredValue84 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue82), (java.lang.Object)(recoveredValue83));
      java.lang.String recoveredValue85 = "q=@,b9F0p-[4V=@v`\u001eqk\u0000`\u0002";
      java.lang.String recoveredValue86 = com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(recoveredValue85));
      java.lang.String recoveredValue87 = "com.spire.presentation.packages.sprzib";
      java.lang.Object recoveredValue88 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue86), (java.lang.Object)(recoveredValue87));
      java.lang.String recoveredValue89 = "\u001eG/V\rC)J\u000bC1K9C)M/\f\ri\u0014z";
      java.lang.String recoveredValue90 = com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(recoveredValue89));
      java.lang.String recoveredValue91 = "com.spire.presentation.packages.sprsrb";
      java.lang.Object recoveredValue92 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue90), (java.lang.Object)(recoveredValue91));
      java.lang.String recoveredValue93 = "\u001bW*F\bS,Z\u001aG1^<W*\u001c\by\u0011j";
      java.lang.String recoveredValue94 = com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(recoveredValue93));
      java.lang.String recoveredValue95 = "com.spire.presentation.packages.sprzib";
      java.lang.Object recoveredValue96 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue94), (java.lang.Object)(recoveredValue95));
      java.lang.String recoveredValue97 = "\u001eG/V\u000eV2P8\f\u001eM1N8A)K2L";
      java.lang.String recoveredValue98 = com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(recoveredValue97));
      java.lang.String recoveredValue99 = "com.spire.presentation.packages.sprvtb";
      java.lang.Object recoveredValue100 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue98), (java.lang.Object)(recoveredValue99));
      java.lang.String recoveredValue101 = "\u001bW*F\u000bF7@=\u001c\u0014v\u0019b";
      java.lang.String recoveredValue102 = com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(recoveredValue101));
      java.lang.String recoveredValue103 = "com.spire.presentation.packages.sprukb";
      java.lang.Object recoveredValue104 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue102), (java.lang.Object)(recoveredValue103));
      java.lang.String recoveredValue105 = "a8P)q)M/Gso(N)K";
      java.lang.String recoveredValue106 = com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(recoveredValue105));
      java.lang.String recoveredValue107 = "com.spire.presentation.packages.sprlob";
      java.lang.Object recoveredValue108 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue106), (java.lang.Object)(recoveredValue107));
      java.lang.String recoveredValue109 = "\u0019^?\u001c\u0019^1S+\u001c\u001bW*F\u000bF7@=\u001c\u0000\u0007h\u000b\u0014v\u0019b";
      java.lang.String recoveredValue110 = com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(recoveredValue109));
      java.lang.String recoveredValue111 = "\u0011f\u001cr";
      java.lang.String recoveredValue112 = com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(recoveredValue111));
      java.lang.Object recoveredValue113 = ((com.spire.presentation.packages.sprbrb)(this)).put((java.lang.Object)(recoveredValue110), (java.lang.Object)(recoveredValue112));
      return;
   }

   private void spr_u3020__u2046_(java.lang.String arg0, java.lang.String[] arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = arg1.length;
         if (recoveredValue2 == recoveredValue4) {
            return;
         } else {
            java.lang.Object recoveredValue5 = null;
            java.lang.Class recoveredValue6 = (java.lang.Class)((java.lang.Class)(recoveredValue5));
            java.lang.Class recoveredValue39;
            java.lang.ClassLoader recoveredValue40;
            java.lang.Class recoveredValue41;
            java.lang.Object recoveredValue42;
            tryExitrecoveredValue7: {
      tryExitrecoveredValue8: {
      try {
               java.lang.Class recoveredValue9 = ((java.lang.Object)(this)).getClass();
               java.lang.ClassLoader recoveredValue10 = ((java.lang.Class)(recoveredValue9)).getClassLoader();
               java.lang.ClassLoader recoveredValue11 = recoveredValue10;
               if (recoveredValue10 == null) {
                  java.lang.StringBuilder recoveredValue13 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue13)).insert((int)(0), (java.lang.String)(arg0));
                  java.lang.String recoveredValue15 = arg1[recoveredValue1];
                  java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue14)).append((java.lang.String)(recoveredValue15));
                  java.lang.String recoveredValue17 = "\u0006\u0010C-R4L:Q";
                  java.lang.String recoveredValue18 = com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
                  java.lang.StringBuilder recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue16)).append((java.lang.String)(recoveredValue18));
                  java.lang.String recoveredValue20 = ((java.lang.StringBuilder)(recoveredValue19)).toString();
                  java.lang.Class recoveredValue21 = java.lang.Class.forName((java.lang.String)(recoveredValue20));
                  java.lang.Class recoveredValue22 = recoveredValue21;
                  recoveredValue6 = (java.lang.Class)(recoveredValue22);
                  recoveredValue39 = (java.lang.Class)(recoveredValue22);
      recoveredValue40 = (java.lang.ClassLoader)(recoveredValue11);
                  break tryExitrecoveredValue7;
               } else {
                  java.lang.StringBuilder recoveredValue25 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue26 = ((java.lang.StringBuilder)(recoveredValue25)).append((java.lang.String)(arg0));
                  java.lang.String recoveredValue27 = arg1[recoveredValue1];
                  java.lang.StringBuilder recoveredValue28 = ((java.lang.StringBuilder)(recoveredValue26)).append((java.lang.String)(recoveredValue27));
                  java.lang.String recoveredValue29 = "\u0016\u0015S(B1\\?A";
                  java.lang.String recoveredValue30 = com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(recoveredValue29));
                  java.lang.StringBuilder recoveredValue31 = ((java.lang.StringBuilder)(recoveredValue28)).append((java.lang.String)(recoveredValue30));
                  java.lang.String recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue31)).toString();
                  java.lang.Class recoveredValue33 = ((java.lang.ClassLoader)(recoveredValue11)).loadClass((java.lang.String)(recoveredValue32));
                  java.lang.Class recoveredValue34 = recoveredValue33;
                  recoveredValue6 = (java.lang.Class)(recoveredValue34);
                  recoveredValue41 = (java.lang.Class)(recoveredValue34);
      recoveredValue42 = (java.lang.Object)(recoveredValue11);
                  break tryExitrecoveredValue8;
               }
            } catch (java.lang.ClassNotFoundException recoveredValue36) {
               java.lang.Class recoveredValue37 = recoveredValue6;
               recoveredValue41 = (java.lang.Class)(recoveredValue37);
      recoveredValue42 = (java.lang.Object)(recoveredValue36);
               break tryExitrecoveredValue8;
            }
            }
            joinrecoveredValue43: {
      if (recoveredValue41 == null) {
               
               break joinrecoveredValue43;
            } else {
               tryExitrecoveredValue45: {
         try {
                  java.lang.Object recoveredValue46 = ((java.lang.Class)(recoveredValue41)).newInstance();
                  com.spire.presentation.packages.sprydb recoveredValue47 = (com.spire.presentation.packages.sprydb)((java.lang.Object)(recoveredValue46));
                  ((com.spire.presentation.packages.sprydb)(recoveredValue47)).spr_u2157__u2020_((com.spire.presentation.packages.sprr)(this));
                  
                  break tryExitrecoveredValue45;
               } catch (java.lang.Exception recoveredValue49) {
                  java.lang.InternalError recoveredValue64 = new java.lang.InternalError((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)((";S6\\7FxQ*W9F=\u00121\\+F9\\;Wx]>\u0012"))))))))).append((java.lang.String)(arg0))))).append((java.lang.String)((arg1[recoveredValue1])))))).append((java.lang.String)((com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(("yo<R-K3E.\u0002g\u0002"))))))))).append((java.lang.Object)(recoveredValue49))))).toString())));
                  throw recoveredValue64;
               }
               }
               
               break joinrecoveredValue43;
            }
            }
            int recoveredValue66 = recoveredValue1 + (1);
            int recoveredValue67 = (int)(recoveredValue66);
            int recoveredValue68 = (int)(recoveredValue66);
            recoveredValue1 = recoveredValue67;
            recoveredValue2 = recoveredValue68;
            continue looprecoveredValue3;
      
            }
            joinrecoveredValue69: {
      if (recoveredValue39 == null) {
               
               break joinrecoveredValue69;
            } else {
               tryExitrecoveredValue71: {
         try {
                  java.lang.Object recoveredValue72 = ((java.lang.Class)(recoveredValue39)).newInstance();
                  com.spire.presentation.packages.sprydb recoveredValue73 = (com.spire.presentation.packages.sprydb)((java.lang.Object)(recoveredValue72));
                  ((com.spire.presentation.packages.sprydb)(recoveredValue73)).spr_u2157__u2020_((com.spire.presentation.packages.sprr)(this));
                  
                  break tryExitrecoveredValue71;
               } catch (java.lang.Exception recoveredValue75) {
                  java.lang.InternalError recoveredValue90 = new java.lang.InternalError((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)((";S6\\7FxQ*W9F=\u00121\\+F9\\;Wx]>\u0012"))))))))).append((java.lang.String)(arg0))))).append((java.lang.String)((arg1[recoveredValue1])))))).append((java.lang.String)((com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(("yo<R-K3E.\u0002g\u0002"))))))))).append((java.lang.Object)(recoveredValue75))))).toString())));
                  throw recoveredValue90;
               }
               }
               
               break joinrecoveredValue69;
            }
            }
            int recoveredValue92 = recoveredValue1 + (1);
            int recoveredValue93 = (int)(recoveredValue92);
            int recoveredValue94 = (int)(recoveredValue92);
            recoveredValue1 = recoveredValue93;
            recoveredValue2 = recoveredValue94;
            continue looprecoveredValue3;
         }
      }
   }
}
