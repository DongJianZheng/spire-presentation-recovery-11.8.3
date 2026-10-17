package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.util.Date;
import javax.crypto.Cipher;

public class sprgbj {
   public int spr_u2018_;
   public Date spr_u2020_;
   public String spr_u203C_;
   public Object spr_u201D_;
   public Certificate[] spr_u2031_;
   public final com.spire.presentation.packages.sproaj spr_u2026_;

   public sprgbj(sproaj sproaj, String s, Date date, int i, Object object) {
      this.spr_u2026_ = sproaj;
      this.spr_u2020_ = new Date();
      this.spr_u203C_ = s;
      this.spr_u2020_ = date;
      this.spr_u2018_ = i;
      this.spr_u201D_ = object;
   }

   public sprgbj(sproaj sproaj, String s, Certificate certificate) {
      this.spr_u2026_ = sproaj;
      this.spr_u2020_ = new Date();
      this.spr_u2018_ = 1;
      this.spr_u203C_ = s;
      this.spr_u201D_ = certificate;
      this.spr_u2031_ = null;
   }

   public sprgbj(sproaj sproaj, String s, Date date, int i, Object object, Certificate[] acertificate) {
      this.spr_u2026_ = sproaj;
      this.spr_u2020_ = new Date();
      this.spr_u203C_ = s;
      this.spr_u2020_ = date;
      this.spr_u2018_ = i;
      this.spr_u201D_ = object;
      this.spr_u2031_ = acertificate;
   }

   public String spr_u257D__u2022_/* $VF was: spr╽• */() {
      return this.spr_u203C_;
   }

   public sprgbj(sproaj sproaj, String s, Key key, char[] achar, Certificate[] acertificate) throws Exception {
      this.spr_u2026_ = sproaj;
      this.spr_u2020_ = new Date();
      this.spr_u2018_ = 4;
      this.spr_u203C_ = s;
      this.spr_u2031_ = acertificate;
      byte[] abyte1 = new byte[20];
      boolean flag = true;
      byte[] abyte = abyte1;
      sproaj.spr_u2046_.nextBytes(abyte);
      int i = 1024 + (sproaj.spr_u2046_.nextInt() & 1023);
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      DataOutputStream dataoutputstream;
      (dataoutputstream = new DataOutputStream(bytearrayoutputstream)).writeInt(abyte.length);
      dataoutputstream.write(abyte);
      dataoutputstream.writeInt(i);
      Cipher cipher = sproaj.spr_u2528__u2022_/* $VF was: spr┨• */("PBEWithSHAAnd3-KeyTripleDES-CBC", 1, achar, abyte, i);
      sprgek sprgek = new sprgek(dataoutputstream, cipher);
      dataoutputstream = new DataOutputStream(sprgek);
      sproaj.spr_u25A6__u233E_/* $VF was: spr▦⌾ */(sproaj, key, dataoutputstream);
      dataoutputstream.close();
      this.spr_u201D_ = bytearrayoutputstream.toByteArray();
   }

   public java.lang.Object spr_u2594__u2022_(char[] arg0) throws java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException {
      if (arg0 == null) {
         java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_;
         boolean recoveredValue1 = ((java.lang.Object)(recoveredValue0) instanceof java.security.Key);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            java.lang.Object recoveredValue2 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_;
            return (java.lang.Object)(recoveredValue2);
         }
         int recoveredValue3 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2018_;
         if (!(recoveredValue3 != 4)) {
            java.io.ByteArrayInputStream recoveredValue8 = new java.io.ByteArrayInputStream((byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_)))))))));
            java.io.ByteArrayInputStream recoveredValue9 = recoveredValue8;
            java.io.DataInputStream recoveredValue11 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue9));
            java.io.DataInputStream recoveredValue12 = recoveredValue11;
            try {
               int recoveredValue13 = ((java.io.DataInputStream)(recoveredValue12)).readInt();
               byte[] recoveredValue14 = new byte[recoveredValue13];
               byte[] recoveredValue15 = recoveredValue14;
               ((java.io.DataInputStream)(recoveredValue12)).readFully((byte[])(recoveredValue14));
               int recoveredValue16 = ((java.io.DataInputStream)(recoveredValue12)).readInt();
               int recoveredValue17 = recoveredValue16;
               com.spire.presentation.packages.sproaj recoveredValue18 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
               java.lang.String recoveredValue19 = "PBEWithSHAAnd3-KeyTripleDES-CBC";
               javax.crypto.Cipher recoveredValue20 = ((com.spire.presentation.packages.sproaj)(recoveredValue18)).spr_u2528__u2022_((java.lang.String)(recoveredValue19), (int)(2), (char[])(arg0), (byte[])(recoveredValue15), (int)(recoveredValue17));
               javax.crypto.Cipher recoveredValue21 = recoveredValue20;
               com.spire.presentation.packages.sprsvj recoveredValue23 = new com.spire.presentation.packages.sprsvj((java.io.InputStream)(recoveredValue12), (javax.crypto.Cipher)(recoveredValue21));
               com.spire.presentation.packages.sprsvj recoveredValue24 = recoveredValue23;
               try {
                  com.spire.presentation.packages.sproaj recoveredValue25 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                  java.io.DataInputStream recoveredValue27 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue24));
                  java.security.Key recoveredValue28 = com.spire.presentation.packages.sproaj.spr_u258C__u233E_((com.spire.presentation.packages.sproaj)(recoveredValue25), (java.io.DataInputStream)(recoveredValue27));
                  return (java.lang.Object)(recoveredValue28);
               } catch (java.lang.Exception recoveredValue29) {
                  java.io.ByteArrayInputStream recoveredValue34 = new java.io.ByteArrayInputStream((byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_)))))))));
                  java.io.ByteArrayInputStream recoveredValue35 = recoveredValue34;
                  java.io.DataInputStream recoveredValue37 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue35));
                  java.io.DataInputStream recoveredValue38 = recoveredValue37;
                  int recoveredValue39 = ((java.io.DataInputStream)(recoveredValue37)).readInt();
                  byte[] recoveredValue40 = new byte[recoveredValue39];
                  byte[] recoveredValue41 = recoveredValue40;
                  ((java.io.DataInputStream)(recoveredValue37)).readFully((byte[])(recoveredValue40));
                  int recoveredValue42 = ((java.io.DataInputStream)(recoveredValue37)).readInt();
                  int recoveredValue43 = recoveredValue42;
                  com.spire.presentation.packages.sproaj recoveredValue44 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                  java.lang.String recoveredValue45 = "2h\u001fq\u0015t X5M\u0019n\u0018I8[1t\u0014)]Q\u0015c$h\u0019j\u001c\u007f4_#73X3";
                  java.lang.String recoveredValue46 = com.spire.presentation.packages.sprebda.spr_u2156__u201C_((java.lang.String)(recoveredValue45));
                  javax.crypto.Cipher recoveredValue47 = ((com.spire.presentation.packages.sproaj)(recoveredValue44)).spr_u2528__u2022_((java.lang.String)(recoveredValue46), (int)(2), (char[])(arg0), (byte[])(recoveredValue41), (int)(recoveredValue43));
                  javax.crypto.Cipher recoveredValue48 = recoveredValue47;
                  com.spire.presentation.packages.sprsvj recoveredValue50 = new com.spire.presentation.packages.sprsvj((java.io.InputStream)(recoveredValue38), (javax.crypto.Cipher)(recoveredValue48));
                  com.spire.presentation.packages.sprsvj recoveredValue51 = recoveredValue50;
                  java.lang.Object recoveredValue52 = null;
                  java.security.Key recoveredValue111;
                  tryExitrecoveredValue53: {
            try {
                     com.spire.presentation.packages.sproaj recoveredValue54 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                     java.io.DataInputStream recoveredValue56 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue51));
                     java.security.Key recoveredValue57 = com.spire.presentation.packages.sproaj.spr_u258C__u233E_((com.spire.presentation.packages.sproaj)(recoveredValue54), (java.io.DataInputStream)(recoveredValue56));
                     java.security.Key recoveredValue58 = recoveredValue57;
                     recoveredValue111 = (java.security.Key)(recoveredValue58);
                     break tryExitrecoveredValue53;
                  } catch (java.lang.Exception recoveredValue60) {
                     java.io.ByteArrayInputStream recoveredValue65 = new java.io.ByteArrayInputStream((byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_)))))))));
                     java.io.ByteArrayInputStream recoveredValue66 = recoveredValue65;
                     java.io.DataInputStream recoveredValue68 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue66));
                     java.io.DataInputStream recoveredValue69 = recoveredValue68;
                     int recoveredValue70 = ((java.io.DataInputStream)(recoveredValue68)).readInt();
                     byte[] recoveredValue71 = new byte[recoveredValue70];
                     byte[] recoveredValue72 = recoveredValue71;
                     ((java.io.DataInputStream)(recoveredValue68)).readFully((byte[])(recoveredValue71));
                     int recoveredValue73 = ((java.io.DataInputStream)(recoveredValue68)).readInt();
                     int recoveredValue74 = recoveredValue73;
                     com.spire.presentation.packages.sproaj recoveredValue75 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                     java.lang.String recoveredValue76 = "-.\u0006\u0012 \u00075+\u0016*1\n#\u0003\f&Qo)'\u001b\u0016\u0010+\u0012.\u0007\u0006'\u0011O\u0001 \u0001";
                     java.lang.String recoveredValue77 = com.spire.presentation.packages.sprfkba.spr_u2156__u201C_((java.lang.String)(recoveredValue76));
                     javax.crypto.Cipher recoveredValue78 = ((com.spire.presentation.packages.sproaj)(recoveredValue75)).spr_u2528__u2022_((java.lang.String)(recoveredValue77), (int)(2), (char[])(arg0), (byte[])(recoveredValue72), (int)(recoveredValue74));
                     javax.crypto.Cipher recoveredValue79 = recoveredValue78;
                     com.spire.presentation.packages.sprsvj recoveredValue81 = new com.spire.presentation.packages.sprsvj((java.io.InputStream)(recoveredValue69), (javax.crypto.Cipher)(recoveredValue79));
                     com.spire.presentation.packages.sprsvj recoveredValue82 = recoveredValue81;
                     com.spire.presentation.packages.sproaj recoveredValue83 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                     java.io.DataInputStream recoveredValue85 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue82));
                     java.security.Key recoveredValue86 = com.spire.presentation.packages.sproaj.spr_u258C__u233E_((com.spire.presentation.packages.sproaj)(recoveredValue83), (java.io.DataInputStream)(recoveredValue85));
                     java.security.Key recoveredValue87 = recoveredValue86;
                     if (!(recoveredValue86 == null)) {
                        java.io.ByteArrayOutputStream recoveredValue89 = new java.io.ByteArrayOutputStream();
                        java.io.ByteArrayOutputStream recoveredValue90 = recoveredValue89;
                        java.io.DataOutputStream recoveredValue92 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue90));
                        java.io.DataOutputStream recoveredValue93 = recoveredValue92;
                        int recoveredValue94 = recoveredValue72.length;
                        ((java.io.DataOutputStream)(recoveredValue92)).writeInt((int)(recoveredValue94));
                        ((java.io.DataOutputStream)(recoveredValue93)).write((byte[])(recoveredValue72));
                        ((java.io.DataOutputStream)(recoveredValue93)).writeInt((int)(recoveredValue74));
                        com.spire.presentation.packages.sproaj recoveredValue95 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                        java.lang.String recoveredValue96 = "PBEWithSHAAnd3-KeyTripleDES-CBC";
                        javax.crypto.Cipher recoveredValue97 = ((com.spire.presentation.packages.sproaj)(recoveredValue95)).spr_u2528__u2022_((java.lang.String)(recoveredValue96), (int)(1), (char[])(arg0), (byte[])(recoveredValue72), (int)(recoveredValue74));
                        javax.crypto.Cipher recoveredValue98 = recoveredValue97;
                        com.spire.presentation.packages.sprgek recoveredValue100 = new com.spire.presentation.packages.sprgek((java.io.OutputStream)(recoveredValue93), (javax.crypto.Cipher)(recoveredValue98));
                        com.spire.presentation.packages.sprgek recoveredValue101 = recoveredValue100;
                        java.io.DataOutputStream recoveredValue103 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue101));
                        java.io.DataOutputStream recoveredValue104 = recoveredValue103;
                        com.spire.presentation.packages.sproaj recoveredValue105 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                        com.spire.presentation.packages.sproaj.spr_u25A6__u233E_((com.spire.presentation.packages.sproaj)(recoveredValue105), (java.security.Key)(recoveredValue87), (java.io.DataOutputStream)(recoveredValue104));
                        ((java.io.DataOutputStream)(recoveredValue104)).close();
                        byte[] recoveredValue106 = ((java.io.ByteArrayOutputStream)(recoveredValue90)).toByteArray();
                        ((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_ = recoveredValue106;
                        return (java.lang.Object)(recoveredValue87);
                     }
                     java.security.UnrecoverableKeyException recoveredValue110 = new java.security.UnrecoverableKeyException((java.lang.String)((com.spire.presentation.packages.sprebda.spr_u2156__u201C_((java.lang.String)(("t\u001f:\u001d{\u0004y\u0018"))))));
                     throw recoveredValue110;
                  }
                  }
                  if (!(recoveredValue111 == null)) {
                     java.io.ByteArrayOutputStream recoveredValue113 = new java.io.ByteArrayOutputStream();
                     java.io.ByteArrayOutputStream recoveredValue114 = recoveredValue113;
                     java.io.DataOutputStream recoveredValue116 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue114));
                     java.io.DataOutputStream recoveredValue117 = recoveredValue116;
                     int recoveredValue118 = recoveredValue41.length;
                     ((java.io.DataOutputStream)(recoveredValue116)).writeInt((int)(recoveredValue118));
                     ((java.io.DataOutputStream)(recoveredValue117)).write((byte[])(recoveredValue41));
                     ((java.io.DataOutputStream)(recoveredValue117)).writeInt((int)(recoveredValue43));
                     com.spire.presentation.packages.sproaj recoveredValue119 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                     java.lang.String recoveredValue120 = "PBEWithSHAAnd3-KeyTripleDES-CBC";
                     javax.crypto.Cipher recoveredValue121 = ((com.spire.presentation.packages.sproaj)(recoveredValue119)).spr_u2528__u2022_((java.lang.String)(recoveredValue120), (int)(1), (char[])(arg0), (byte[])(recoveredValue41), (int)(recoveredValue43));
                     javax.crypto.Cipher recoveredValue122 = recoveredValue121;
                     com.spire.presentation.packages.sprgek recoveredValue124 = new com.spire.presentation.packages.sprgek((java.io.OutputStream)(recoveredValue117), (javax.crypto.Cipher)(recoveredValue122));
                     com.spire.presentation.packages.sprgek recoveredValue125 = recoveredValue124;
                     java.io.DataOutputStream recoveredValue127 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue125));
                     java.io.DataOutputStream recoveredValue128 = recoveredValue127;
                     com.spire.presentation.packages.sproaj recoveredValue129 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                     com.spire.presentation.packages.sproaj.spr_u25A6__u233E_((com.spire.presentation.packages.sproaj)(recoveredValue129), (java.security.Key)(recoveredValue111), (java.io.DataOutputStream)(recoveredValue128));
                     ((java.io.DataOutputStream)(recoveredValue128)).close();
                     byte[] recoveredValue130 = ((java.io.ByteArrayOutputStream)(recoveredValue114)).toByteArray();
                     ((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_ = recoveredValue130;
                     return (java.lang.Object)(recoveredValue111);
                  }
                  java.security.UnrecoverableKeyException recoveredValue134 = new java.security.UnrecoverableKeyException((java.lang.String)((com.spire.presentation.packages.sprebda.spr_u2156__u201C_((java.lang.String)(("t\u001f:\u001d{\u0004y\u0018"))))));
                  throw recoveredValue134;
               }
            } catch (java.lang.Exception recoveredValue135) {
               java.security.UnrecoverableKeyException recoveredValue139 = new java.security.UnrecoverableKeyException((java.lang.String)((com.spire.presentation.packages.sprfkba.spr_u2156__u201C_((java.lang.String)(("\f-B/\u00036\u0001*"))))));
               throw recoveredValue139;
            }
         }
         java.lang.RuntimeException recoveredValue143 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprebda.spr_u2156__u201C_((java.lang.String)(("\u0016u\u0002}\u0015nPi\u001fw\u0015n\u0018s\u001e}Q"))))));
         throw recoveredValue143;
      } else {
         int recoveredValue144 = arg0.length;
         if (recoveredValue144 != 0) {
            int recoveredValue145 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2018_;
            if (!(recoveredValue145 != 4)) {
               java.io.ByteArrayInputStream recoveredValue150 = new java.io.ByteArrayInputStream((byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_)))))))));
               java.io.ByteArrayInputStream recoveredValue151 = recoveredValue150;
               java.io.DataInputStream recoveredValue153 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue151));
               java.io.DataInputStream recoveredValue154 = recoveredValue153;
               try {
                  int recoveredValue155 = ((java.io.DataInputStream)(recoveredValue154)).readInt();
                  byte[] recoveredValue156 = new byte[recoveredValue155];
                  byte[] recoveredValue157 = recoveredValue156;
                  ((java.io.DataInputStream)(recoveredValue154)).readFully((byte[])(recoveredValue156));
                  int recoveredValue158 = ((java.io.DataInputStream)(recoveredValue154)).readInt();
                  int recoveredValue159 = recoveredValue158;
                  com.spire.presentation.packages.sproaj recoveredValue160 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                  java.lang.String recoveredValue161 = "PBEWithSHAAnd3-KeyTripleDES-CBC";
                  javax.crypto.Cipher recoveredValue162 = ((com.spire.presentation.packages.sproaj)(recoveredValue160)).spr_u2528__u2022_((java.lang.String)(recoveredValue161), (int)(2), (char[])(arg0), (byte[])(recoveredValue157), (int)(recoveredValue159));
                  javax.crypto.Cipher recoveredValue163 = recoveredValue162;
                  com.spire.presentation.packages.sprsvj recoveredValue165 = new com.spire.presentation.packages.sprsvj((java.io.InputStream)(recoveredValue154), (javax.crypto.Cipher)(recoveredValue163));
                  com.spire.presentation.packages.sprsvj recoveredValue166 = recoveredValue165;
                  try {
                     com.spire.presentation.packages.sproaj recoveredValue167 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                     java.io.DataInputStream recoveredValue169 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue166));
                     java.security.Key recoveredValue170 = com.spire.presentation.packages.sproaj.spr_u258C__u233E_((com.spire.presentation.packages.sproaj)(recoveredValue167), (java.io.DataInputStream)(recoveredValue169));
                     return (java.lang.Object)(recoveredValue170);
                  } catch (java.lang.Exception recoveredValue171) {
                     java.io.ByteArrayInputStream recoveredValue176 = new java.io.ByteArrayInputStream((byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_)))))))));
                     java.io.ByteArrayInputStream recoveredValue177 = recoveredValue176;
                     java.io.DataInputStream recoveredValue179 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue177));
                     java.io.DataInputStream recoveredValue180 = recoveredValue179;
                     int recoveredValue181 = ((java.io.DataInputStream)(recoveredValue179)).readInt();
                     byte[] recoveredValue182 = new byte[recoveredValue181];
                     byte[] recoveredValue183 = recoveredValue182;
                     ((java.io.DataInputStream)(recoveredValue179)).readFully((byte[])(recoveredValue182));
                     int recoveredValue184 = ((java.io.DataInputStream)(recoveredValue179)).readInt();
                     int recoveredValue185 = recoveredValue184;
                     com.spire.presentation.packages.sproaj recoveredValue186 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                     java.lang.String recoveredValue187 = "2h\u001fq\u0015t X5M\u0019n\u0018I8[1t\u0014)]Q\u0015c$h\u0019j\u001c\u007f4_#73X3";
                     java.lang.String recoveredValue188 = com.spire.presentation.packages.sprebda.spr_u2156__u201C_((java.lang.String)(recoveredValue187));
                     javax.crypto.Cipher recoveredValue189 = ((com.spire.presentation.packages.sproaj)(recoveredValue186)).spr_u2528__u2022_((java.lang.String)(recoveredValue188), (int)(2), (char[])(arg0), (byte[])(recoveredValue183), (int)(recoveredValue185));
                     javax.crypto.Cipher recoveredValue190 = recoveredValue189;
                     com.spire.presentation.packages.sprsvj recoveredValue192 = new com.spire.presentation.packages.sprsvj((java.io.InputStream)(recoveredValue180), (javax.crypto.Cipher)(recoveredValue190));
                     com.spire.presentation.packages.sprsvj recoveredValue193 = recoveredValue192;
                     java.lang.Object recoveredValue194 = null;
                     java.security.Key recoveredValue253;
                     tryExitrecoveredValue195: {
               try {
                        com.spire.presentation.packages.sproaj recoveredValue196 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                        java.io.DataInputStream recoveredValue198 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue193));
                        java.security.Key recoveredValue199 = com.spire.presentation.packages.sproaj.spr_u258C__u233E_((com.spire.presentation.packages.sproaj)(recoveredValue196), (java.io.DataInputStream)(recoveredValue198));
                        java.security.Key recoveredValue200 = recoveredValue199;
                        recoveredValue253 = (java.security.Key)(recoveredValue200);
                        break tryExitrecoveredValue195;
                     } catch (java.lang.Exception recoveredValue202) {
                        java.io.ByteArrayInputStream recoveredValue207 = new java.io.ByteArrayInputStream((byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_)))))))));
                        java.io.ByteArrayInputStream recoveredValue208 = recoveredValue207;
                        java.io.DataInputStream recoveredValue210 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue208));
                        java.io.DataInputStream recoveredValue211 = recoveredValue210;
                        int recoveredValue212 = ((java.io.DataInputStream)(recoveredValue210)).readInt();
                        byte[] recoveredValue213 = new byte[recoveredValue212];
                        byte[] recoveredValue214 = recoveredValue213;
                        ((java.io.DataInputStream)(recoveredValue210)).readFully((byte[])(recoveredValue213));
                        int recoveredValue215 = ((java.io.DataInputStream)(recoveredValue210)).readInt();
                        int recoveredValue216 = recoveredValue215;
                        com.spire.presentation.packages.sproaj recoveredValue217 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                        java.lang.String recoveredValue218 = "-.\u0006\u0012 \u00075+\u0016*1\n#\u0003\f&Qo)'\u001b\u0016\u0010+\u0012.\u0007\u0006'\u0011O\u0001 \u0001";
                        java.lang.String recoveredValue219 = com.spire.presentation.packages.sprfkba.spr_u2156__u201C_((java.lang.String)(recoveredValue218));
                        javax.crypto.Cipher recoveredValue220 = ((com.spire.presentation.packages.sproaj)(recoveredValue217)).spr_u2528__u2022_((java.lang.String)(recoveredValue219), (int)(2), (char[])(arg0), (byte[])(recoveredValue214), (int)(recoveredValue216));
                        javax.crypto.Cipher recoveredValue221 = recoveredValue220;
                        com.spire.presentation.packages.sprsvj recoveredValue223 = new com.spire.presentation.packages.sprsvj((java.io.InputStream)(recoveredValue211), (javax.crypto.Cipher)(recoveredValue221));
                        com.spire.presentation.packages.sprsvj recoveredValue224 = recoveredValue223;
                        com.spire.presentation.packages.sproaj recoveredValue225 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                        java.io.DataInputStream recoveredValue227 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue224));
                        java.security.Key recoveredValue228 = com.spire.presentation.packages.sproaj.spr_u258C__u233E_((com.spire.presentation.packages.sproaj)(recoveredValue225), (java.io.DataInputStream)(recoveredValue227));
                        java.security.Key recoveredValue229 = recoveredValue228;
                        if (!(recoveredValue228 == null)) {
                           java.io.ByteArrayOutputStream recoveredValue231 = new java.io.ByteArrayOutputStream();
                           java.io.ByteArrayOutputStream recoveredValue232 = recoveredValue231;
                           java.io.DataOutputStream recoveredValue234 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue232));
                           java.io.DataOutputStream recoveredValue235 = recoveredValue234;
                           int recoveredValue236 = recoveredValue214.length;
                           ((java.io.DataOutputStream)(recoveredValue234)).writeInt((int)(recoveredValue236));
                           ((java.io.DataOutputStream)(recoveredValue235)).write((byte[])(recoveredValue214));
                           ((java.io.DataOutputStream)(recoveredValue235)).writeInt((int)(recoveredValue216));
                           com.spire.presentation.packages.sproaj recoveredValue237 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                           java.lang.String recoveredValue238 = "PBEWithSHAAnd3-KeyTripleDES-CBC";
                           javax.crypto.Cipher recoveredValue239 = ((com.spire.presentation.packages.sproaj)(recoveredValue237)).spr_u2528__u2022_((java.lang.String)(recoveredValue238), (int)(1), (char[])(arg0), (byte[])(recoveredValue214), (int)(recoveredValue216));
                           javax.crypto.Cipher recoveredValue240 = recoveredValue239;
                           com.spire.presentation.packages.sprgek recoveredValue242 = new com.spire.presentation.packages.sprgek((java.io.OutputStream)(recoveredValue235), (javax.crypto.Cipher)(recoveredValue240));
                           com.spire.presentation.packages.sprgek recoveredValue243 = recoveredValue242;
                           java.io.DataOutputStream recoveredValue245 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue243));
                           java.io.DataOutputStream recoveredValue246 = recoveredValue245;
                           com.spire.presentation.packages.sproaj recoveredValue247 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                           com.spire.presentation.packages.sproaj.spr_u25A6__u233E_((com.spire.presentation.packages.sproaj)(recoveredValue247), (java.security.Key)(recoveredValue229), (java.io.DataOutputStream)(recoveredValue246));
                           ((java.io.DataOutputStream)(recoveredValue246)).close();
                           byte[] recoveredValue248 = ((java.io.ByteArrayOutputStream)(recoveredValue232)).toByteArray();
                           ((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_ = recoveredValue248;
                           return (java.lang.Object)(recoveredValue229);
                        }
                        java.security.UnrecoverableKeyException recoveredValue252 = new java.security.UnrecoverableKeyException((java.lang.String)((com.spire.presentation.packages.sprebda.spr_u2156__u201C_((java.lang.String)(("t\u001f:\u001d{\u0004y\u0018"))))));
                        throw recoveredValue252;
                     }
                     }
                     if (!(recoveredValue253 == null)) {
                        java.io.ByteArrayOutputStream recoveredValue255 = new java.io.ByteArrayOutputStream();
                        java.io.ByteArrayOutputStream recoveredValue256 = recoveredValue255;
                        java.io.DataOutputStream recoveredValue258 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue256));
                        java.io.DataOutputStream recoveredValue259 = recoveredValue258;
                        int recoveredValue260 = recoveredValue183.length;
                        ((java.io.DataOutputStream)(recoveredValue258)).writeInt((int)(recoveredValue260));
                        ((java.io.DataOutputStream)(recoveredValue259)).write((byte[])(recoveredValue183));
                        ((java.io.DataOutputStream)(recoveredValue259)).writeInt((int)(recoveredValue185));
                        com.spire.presentation.packages.sproaj recoveredValue261 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                        java.lang.String recoveredValue262 = "PBEWithSHAAnd3-KeyTripleDES-CBC";
                        javax.crypto.Cipher recoveredValue263 = ((com.spire.presentation.packages.sproaj)(recoveredValue261)).spr_u2528__u2022_((java.lang.String)(recoveredValue262), (int)(1), (char[])(arg0), (byte[])(recoveredValue183), (int)(recoveredValue185));
                        javax.crypto.Cipher recoveredValue264 = recoveredValue263;
                        com.spire.presentation.packages.sprgek recoveredValue266 = new com.spire.presentation.packages.sprgek((java.io.OutputStream)(recoveredValue259), (javax.crypto.Cipher)(recoveredValue264));
                        com.spire.presentation.packages.sprgek recoveredValue267 = recoveredValue266;
                        java.io.DataOutputStream recoveredValue269 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue267));
                        java.io.DataOutputStream recoveredValue270 = recoveredValue269;
                        com.spire.presentation.packages.sproaj recoveredValue271 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                        com.spire.presentation.packages.sproaj.spr_u25A6__u233E_((com.spire.presentation.packages.sproaj)(recoveredValue271), (java.security.Key)(recoveredValue253), (java.io.DataOutputStream)(recoveredValue270));
                        ((java.io.DataOutputStream)(recoveredValue270)).close();
                        byte[] recoveredValue272 = ((java.io.ByteArrayOutputStream)(recoveredValue256)).toByteArray();
                        ((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_ = recoveredValue272;
                        return (java.lang.Object)(recoveredValue253);
                     }
                     java.security.UnrecoverableKeyException recoveredValue276 = new java.security.UnrecoverableKeyException((java.lang.String)((com.spire.presentation.packages.sprebda.spr_u2156__u201C_((java.lang.String)(("t\u001f:\u001d{\u0004y\u0018"))))));
                     throw recoveredValue276;
                  }
               } catch (java.lang.Exception recoveredValue277) {
                  java.security.UnrecoverableKeyException recoveredValue281 = new java.security.UnrecoverableKeyException((java.lang.String)((com.spire.presentation.packages.sprfkba.spr_u2156__u201C_((java.lang.String)(("\f-B/\u00036\u0001*"))))));
                  throw recoveredValue281;
               }
            }
            java.lang.RuntimeException recoveredValue285 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprebda.spr_u2156__u201C_((java.lang.String)(("\u0016u\u0002}\u0015nPi\u001fw\u0015n\u0018s\u001e}Q"))))));
            throw recoveredValue285;
         } else {
            java.lang.Object recoveredValue286 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_;
            boolean recoveredValue287 = ((java.lang.Object)(recoveredValue286) instanceof java.security.Key);
            if (!((recoveredValue287 ? 1 : 0) == 0)) {
               java.lang.Object recoveredValue288 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_;
               return (java.lang.Object)(recoveredValue288);
            }
            int recoveredValue289 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2018_;
            if (!(recoveredValue289 != 4)) {
               java.io.ByteArrayInputStream recoveredValue294 = new java.io.ByteArrayInputStream((byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_)))))))));
               java.io.ByteArrayInputStream recoveredValue295 = recoveredValue294;
               java.io.DataInputStream recoveredValue297 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue295));
               java.io.DataInputStream recoveredValue298 = recoveredValue297;
               try {
                  int recoveredValue299 = ((java.io.DataInputStream)(recoveredValue298)).readInt();
                  byte[] recoveredValue300 = new byte[recoveredValue299];
                  byte[] recoveredValue301 = recoveredValue300;
                  ((java.io.DataInputStream)(recoveredValue298)).readFully((byte[])(recoveredValue300));
                  int recoveredValue302 = ((java.io.DataInputStream)(recoveredValue298)).readInt();
                  int recoveredValue303 = recoveredValue302;
                  com.spire.presentation.packages.sproaj recoveredValue304 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                  java.lang.String recoveredValue305 = "PBEWithSHAAnd3-KeyTripleDES-CBC";
                  javax.crypto.Cipher recoveredValue306 = ((com.spire.presentation.packages.sproaj)(recoveredValue304)).spr_u2528__u2022_((java.lang.String)(recoveredValue305), (int)(2), (char[])(arg0), (byte[])(recoveredValue301), (int)(recoveredValue303));
                  javax.crypto.Cipher recoveredValue307 = recoveredValue306;
                  com.spire.presentation.packages.sprsvj recoveredValue309 = new com.spire.presentation.packages.sprsvj((java.io.InputStream)(recoveredValue298), (javax.crypto.Cipher)(recoveredValue307));
                  com.spire.presentation.packages.sprsvj recoveredValue310 = recoveredValue309;
                  try {
                     com.spire.presentation.packages.sproaj recoveredValue311 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                     java.io.DataInputStream recoveredValue313 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue310));
                     java.security.Key recoveredValue314 = com.spire.presentation.packages.sproaj.spr_u258C__u233E_((com.spire.presentation.packages.sproaj)(recoveredValue311), (java.io.DataInputStream)(recoveredValue313));
                     return (java.lang.Object)(recoveredValue314);
                  } catch (java.lang.Exception recoveredValue315) {
                     java.io.ByteArrayInputStream recoveredValue320 = new java.io.ByteArrayInputStream((byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_)))))))));
                     java.io.ByteArrayInputStream recoveredValue321 = recoveredValue320;
                     java.io.DataInputStream recoveredValue323 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue321));
                     java.io.DataInputStream recoveredValue324 = recoveredValue323;
                     int recoveredValue325 = ((java.io.DataInputStream)(recoveredValue323)).readInt();
                     byte[] recoveredValue326 = new byte[recoveredValue325];
                     byte[] recoveredValue327 = recoveredValue326;
                     ((java.io.DataInputStream)(recoveredValue323)).readFully((byte[])(recoveredValue326));
                     int recoveredValue328 = ((java.io.DataInputStream)(recoveredValue323)).readInt();
                     int recoveredValue329 = recoveredValue328;
                     com.spire.presentation.packages.sproaj recoveredValue330 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                     java.lang.String recoveredValue331 = "2h\u001fq\u0015t X5M\u0019n\u0018I8[1t\u0014)]Q\u0015c$h\u0019j\u001c\u007f4_#73X3";
                     java.lang.String recoveredValue332 = com.spire.presentation.packages.sprebda.spr_u2156__u201C_((java.lang.String)(recoveredValue331));
                     javax.crypto.Cipher recoveredValue333 = ((com.spire.presentation.packages.sproaj)(recoveredValue330)).spr_u2528__u2022_((java.lang.String)(recoveredValue332), (int)(2), (char[])(arg0), (byte[])(recoveredValue327), (int)(recoveredValue329));
                     javax.crypto.Cipher recoveredValue334 = recoveredValue333;
                     com.spire.presentation.packages.sprsvj recoveredValue336 = new com.spire.presentation.packages.sprsvj((java.io.InputStream)(recoveredValue324), (javax.crypto.Cipher)(recoveredValue334));
                     com.spire.presentation.packages.sprsvj recoveredValue337 = recoveredValue336;
                     java.lang.Object recoveredValue338 = null;
                     java.security.Key recoveredValue397;
                     tryExitrecoveredValue339: {
               try {
                        com.spire.presentation.packages.sproaj recoveredValue340 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                        java.io.DataInputStream recoveredValue342 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue337));
                        java.security.Key recoveredValue343 = com.spire.presentation.packages.sproaj.spr_u258C__u233E_((com.spire.presentation.packages.sproaj)(recoveredValue340), (java.io.DataInputStream)(recoveredValue342));
                        java.security.Key recoveredValue344 = recoveredValue343;
                        recoveredValue397 = (java.security.Key)(recoveredValue344);
                        break tryExitrecoveredValue339;
                     } catch (java.lang.Exception recoveredValue346) {
                        java.io.ByteArrayInputStream recoveredValue351 = new java.io.ByteArrayInputStream((byte[])(((byte[])((java.lang.Object)(((byte[])((java.lang.Object)((((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_)))))))));
                        java.io.ByteArrayInputStream recoveredValue352 = recoveredValue351;
                        java.io.DataInputStream recoveredValue354 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue352));
                        java.io.DataInputStream recoveredValue355 = recoveredValue354;
                        int recoveredValue356 = ((java.io.DataInputStream)(recoveredValue354)).readInt();
                        byte[] recoveredValue357 = new byte[recoveredValue356];
                        byte[] recoveredValue358 = recoveredValue357;
                        ((java.io.DataInputStream)(recoveredValue354)).readFully((byte[])(recoveredValue357));
                        int recoveredValue359 = ((java.io.DataInputStream)(recoveredValue354)).readInt();
                        int recoveredValue360 = recoveredValue359;
                        com.spire.presentation.packages.sproaj recoveredValue361 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                        java.lang.String recoveredValue362 = "-.\u0006\u0012 \u00075+\u0016*1\n#\u0003\f&Qo)'\u001b\u0016\u0010+\u0012.\u0007\u0006'\u0011O\u0001 \u0001";
                        java.lang.String recoveredValue363 = com.spire.presentation.packages.sprfkba.spr_u2156__u201C_((java.lang.String)(recoveredValue362));
                        javax.crypto.Cipher recoveredValue364 = ((com.spire.presentation.packages.sproaj)(recoveredValue361)).spr_u2528__u2022_((java.lang.String)(recoveredValue363), (int)(2), (char[])(arg0), (byte[])(recoveredValue358), (int)(recoveredValue360));
                        javax.crypto.Cipher recoveredValue365 = recoveredValue364;
                        com.spire.presentation.packages.sprsvj recoveredValue367 = new com.spire.presentation.packages.sprsvj((java.io.InputStream)(recoveredValue355), (javax.crypto.Cipher)(recoveredValue365));
                        com.spire.presentation.packages.sprsvj recoveredValue368 = recoveredValue367;
                        com.spire.presentation.packages.sproaj recoveredValue369 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                        java.io.DataInputStream recoveredValue371 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue368));
                        java.security.Key recoveredValue372 = com.spire.presentation.packages.sproaj.spr_u258C__u233E_((com.spire.presentation.packages.sproaj)(recoveredValue369), (java.io.DataInputStream)(recoveredValue371));
                        java.security.Key recoveredValue373 = recoveredValue372;
                        if (!(recoveredValue372 == null)) {
                           java.io.ByteArrayOutputStream recoveredValue375 = new java.io.ByteArrayOutputStream();
                           java.io.ByteArrayOutputStream recoveredValue376 = recoveredValue375;
                           java.io.DataOutputStream recoveredValue378 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue376));
                           java.io.DataOutputStream recoveredValue379 = recoveredValue378;
                           int recoveredValue380 = recoveredValue358.length;
                           ((java.io.DataOutputStream)(recoveredValue378)).writeInt((int)(recoveredValue380));
                           ((java.io.DataOutputStream)(recoveredValue379)).write((byte[])(recoveredValue358));
                           ((java.io.DataOutputStream)(recoveredValue379)).writeInt((int)(recoveredValue360));
                           com.spire.presentation.packages.sproaj recoveredValue381 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                           java.lang.String recoveredValue382 = "PBEWithSHAAnd3-KeyTripleDES-CBC";
                           javax.crypto.Cipher recoveredValue383 = ((com.spire.presentation.packages.sproaj)(recoveredValue381)).spr_u2528__u2022_((java.lang.String)(recoveredValue382), (int)(1), (char[])(arg0), (byte[])(recoveredValue358), (int)(recoveredValue360));
                           javax.crypto.Cipher recoveredValue384 = recoveredValue383;
                           com.spire.presentation.packages.sprgek recoveredValue386 = new com.spire.presentation.packages.sprgek((java.io.OutputStream)(recoveredValue379), (javax.crypto.Cipher)(recoveredValue384));
                           com.spire.presentation.packages.sprgek recoveredValue387 = recoveredValue386;
                           java.io.DataOutputStream recoveredValue389 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue387));
                           java.io.DataOutputStream recoveredValue390 = recoveredValue389;
                           com.spire.presentation.packages.sproaj recoveredValue391 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                           com.spire.presentation.packages.sproaj.spr_u25A6__u233E_((com.spire.presentation.packages.sproaj)(recoveredValue391), (java.security.Key)(recoveredValue373), (java.io.DataOutputStream)(recoveredValue390));
                           ((java.io.DataOutputStream)(recoveredValue390)).close();
                           byte[] recoveredValue392 = ((java.io.ByteArrayOutputStream)(recoveredValue376)).toByteArray();
                           ((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_ = recoveredValue392;
                           return (java.lang.Object)(recoveredValue373);
                        }
                        java.security.UnrecoverableKeyException recoveredValue396 = new java.security.UnrecoverableKeyException((java.lang.String)((com.spire.presentation.packages.sprebda.spr_u2156__u201C_((java.lang.String)(("t\u001f:\u001d{\u0004y\u0018"))))));
                        throw recoveredValue396;
                     }
                     }
                     if (!(recoveredValue397 == null)) {
                        java.io.ByteArrayOutputStream recoveredValue399 = new java.io.ByteArrayOutputStream();
                        java.io.ByteArrayOutputStream recoveredValue400 = recoveredValue399;
                        java.io.DataOutputStream recoveredValue402 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue400));
                        java.io.DataOutputStream recoveredValue403 = recoveredValue402;
                        int recoveredValue404 = recoveredValue327.length;
                        ((java.io.DataOutputStream)(recoveredValue402)).writeInt((int)(recoveredValue404));
                        ((java.io.DataOutputStream)(recoveredValue403)).write((byte[])(recoveredValue327));
                        ((java.io.DataOutputStream)(recoveredValue403)).writeInt((int)(recoveredValue329));
                        com.spire.presentation.packages.sproaj recoveredValue405 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                        java.lang.String recoveredValue406 = "PBEWithSHAAnd3-KeyTripleDES-CBC";
                        javax.crypto.Cipher recoveredValue407 = ((com.spire.presentation.packages.sproaj)(recoveredValue405)).spr_u2528__u2022_((java.lang.String)(recoveredValue406), (int)(1), (char[])(arg0), (byte[])(recoveredValue327), (int)(recoveredValue329));
                        javax.crypto.Cipher recoveredValue408 = recoveredValue407;
                        com.spire.presentation.packages.sprgek recoveredValue410 = new com.spire.presentation.packages.sprgek((java.io.OutputStream)(recoveredValue403), (javax.crypto.Cipher)(recoveredValue408));
                        com.spire.presentation.packages.sprgek recoveredValue411 = recoveredValue410;
                        java.io.DataOutputStream recoveredValue413 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue411));
                        java.io.DataOutputStream recoveredValue414 = recoveredValue413;
                        com.spire.presentation.packages.sproaj recoveredValue415 = ((com.spire.presentation.packages.sprgbj)(this)).spr_u2026_;
                        com.spire.presentation.packages.sproaj.spr_u25A6__u233E_((com.spire.presentation.packages.sproaj)(recoveredValue415), (java.security.Key)(recoveredValue397), (java.io.DataOutputStream)(recoveredValue414));
                        ((java.io.DataOutputStream)(recoveredValue414)).close();
                        byte[] recoveredValue416 = ((java.io.ByteArrayOutputStream)(recoveredValue400)).toByteArray();
                        ((com.spire.presentation.packages.sprgbj)(this)).spr_u201D_ = recoveredValue416;
                        return (java.lang.Object)(recoveredValue397);
                     }
                     java.security.UnrecoverableKeyException recoveredValue420 = new java.security.UnrecoverableKeyException((java.lang.String)((com.spire.presentation.packages.sprebda.spr_u2156__u201C_((java.lang.String)(("t\u001f:\u001d{\u0004y\u0018"))))));
                     throw recoveredValue420;
                  }
               } catch (java.lang.Exception recoveredValue421) {
                  java.security.UnrecoverableKeyException recoveredValue425 = new java.security.UnrecoverableKeyException((java.lang.String)((com.spire.presentation.packages.sprfkba.spr_u2156__u201C_((java.lang.String)(("\f-B/\u00036\u0001*"))))));
                  throw recoveredValue425;
               }
            }
            java.lang.RuntimeException recoveredValue429 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprebda.spr_u2156__u201C_((java.lang.String)(("\u0016u\u0002}\u0015nPi\u001fw\u0015n\u0018s\u001e}Q"))))));
            throw recoveredValue429;
         }
      }
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2018_;
   }

   public Date spr_u2557__u2031_/* $VF was: spr╗‱ */() {
      return this.spr_u2020_;
   }

   public Certificate[] spr_u2586__u2031_/* $VF was: spr▆‱ */() {
      return this.spr_u2031_;
   }

   public Object spr_u2514__u2022_/* $VF was: spr└• */() {
      return this.spr_u201D_;
   }

   public sprgbj(sproaj sproaj, String s, byte[] abyte, Certificate[] acertificate) {
      this.spr_u2026_ = sproaj;
      this.spr_u2020_ = new Date();
      this.spr_u2018_ = 3;
      this.spr_u203C_ = s;
      this.spr_u201D_ = abyte;
      this.spr_u2031_ = acertificate;
   }
}
