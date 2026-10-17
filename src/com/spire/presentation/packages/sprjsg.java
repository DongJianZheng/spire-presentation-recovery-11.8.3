package com.spire.presentation.packages;



import java.security.Provider;
import com.spire.presentation.packages.spravg;
import com.spire.presentation.packages.sprazg;
import com.spire.presentation.packages.sprczl;
import com.spire.presentation.packages.sprebh;
import com.spire.presentation.packages.spriam;
import com.spire.presentation.packages.spriyg;
import com.spire.presentation.packages.sprjah;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprlpb;
import com.spire.presentation.packages.sprmah;
import com.spire.presentation.packages.sprmwg;
import com.spire.presentation.packages.sprmxg;
import com.spire.presentation.packages.sprqj;
import com.spire.presentation.packages.sprqrg;
import com.spire.presentation.packages.sprrk;
import com.spire.presentation.packages.sprryg;
import com.spire.presentation.packages.sprsci;
import com.spire.presentation.packages.sprssg;
import com.spire.presentation.packages.sprsxg;
import com.spire.presentation.packages.sprtm;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprtvg;
import com.spire.presentation.packages.sprvbh;
import com.spire.presentation.packages.sprwvg;
import com.spire.presentation.packages.sprzyg;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.util.Iterator;
import com.spire.presentation.ShapeAlignmentEnum;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.Security;

public class sprjsg {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 1;
      int l1 = 5 << 4 ^ 3;
      int i2 = 4 << 3 ^ 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static void main(java.lang.String[] arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprsci recoveredValue1 = new com.spire.presentation.packages.sprsci();
      int recoveredValue2 = java.security.Security.addProvider((java.security.Provider)(recoveredValue1));
      java.lang.String recoveredValue3 = arg0[0];
      java.lang.String recoveredValue4 = "\u001bx";
      java.lang.String recoveredValue5 = com.spire.presentation.ShapeAlignmentEnum.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
      boolean recoveredValue6 = ((java.lang.String)(recoveredValue3)).equals((java.lang.Object)(recoveredValue5));
      if (!((recoveredValue6 ? 1 : 0) == 0)) {
         java.io.FileInputStream recoveredValue9 = new java.io.FileInputStream((java.lang.String)((arg0[2])));
         java.io.InputStream recoveredValue10 = com.spire.presentation.packages.sprmxg.spr_u250D__u232B_((java.io.InputStream)(recoveredValue9));
         java.io.InputStream recoveredValue11 = recoveredValue10;
         java.io.FileOutputStream recoveredValue21 = new java.io.FileOutputStream((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((arg0[1])))))).append((java.lang.String)((com.spire.presentation.packages.sprlpb.spr_u2156__u201C_((java.lang.String)(("T\u001b\t\u0019"))))))))).toString())));
         java.io.FileOutputStream recoveredValue22 = recoveredValue21;
         int recoveredValue23 = arg0.length;
         if (!(recoveredValue23 != 4)) {
            java.lang.String recoveredValue24 = arg0[1];
            java.lang.String recoveredValue25 = arg0[3];
            char[] recoveredValue26 = ((java.lang.String)(recoveredValue25)).toCharArray();
            java.lang.String recoveredValue27 = "SHA1";
            com.spire.presentation.packages.sprjsg.spr_u2447__u232B_((java.lang.String)(recoveredValue24), (java.io.InputStream)(recoveredValue11), (java.io.OutputStream)(recoveredValue22), (char[])(recoveredValue26), (java.lang.String)(recoveredValue27));
            return;
         }
         java.lang.String recoveredValue28 = arg0[1];
         java.lang.String recoveredValue29 = arg0[3];
         char[] recoveredValue30 = ((java.lang.String)(recoveredValue29)).toCharArray();
         java.lang.String recoveredValue31 = arg0[4];
         com.spire.presentation.packages.sprjsg.spr_u2447__u232B_((java.lang.String)(recoveredValue28), (java.io.InputStream)(recoveredValue11), (java.io.OutputStream)(recoveredValue22), (char[])(recoveredValue30), (java.lang.String)(recoveredValue31));
         return;
      }
      java.lang.String recoveredValue32 = arg0[0];
      java.lang.String recoveredValue33 = "\u001b}";
      java.lang.String recoveredValue34 = com.spire.presentation.ShapeAlignmentEnum.spr_u2156__u201C_((java.lang.String)(recoveredValue33));
      boolean recoveredValue35 = ((java.lang.String)(recoveredValue32)).equals((java.lang.Object)(recoveredValue34));
      if (!((recoveredValue35 ? 1 : 0) == 0)) {
         java.lang.String recoveredValue36 = arg0[1];
         java.lang.String recoveredValue37 = "T\u001b\t\u0019";
         java.lang.String recoveredValue38 = com.spire.presentation.packages.sprlpb.spr_u2156__u201C_((java.lang.String)(recoveredValue37));
         int recoveredValue39 = ((java.lang.String)(recoveredValue36)).indexOf((java.lang.String)(recoveredValue38));
         if (recoveredValue39 >= 0) {
            java.io.FileInputStream recoveredValue42 = new java.io.FileInputStream((java.lang.String)((arg0[1])));
            java.io.FileInputStream recoveredValue43 = recoveredValue42;
            java.io.FileInputStream recoveredValue46 = new java.io.FileInputStream((java.lang.String)((arg0[2])));
            java.io.InputStream recoveredValue47 = com.spire.presentation.packages.sprmxg.spr_u250D__u232B_((java.io.InputStream)(recoveredValue46));
            java.io.InputStream recoveredValue48 = recoveredValue47;
            java.lang.String recoveredValue49 = arg0[1];
            java.lang.String recoveredValue50 = arg0[1];
            int recoveredValue51 = ((java.lang.String)(recoveredValue50)).length();
            int recoveredValue52 = (recoveredValue51 - 4);
            java.lang.String recoveredValue53 = ((java.lang.String)(recoveredValue49)).substring((int)(0), (int)(recoveredValue52));
            com.spire.presentation.packages.sprjsg.spr_u322B__u20E1__u2326_((java.io.InputStream)(recoveredValue43), (java.io.InputStream)(recoveredValue48), (java.lang.String)(recoveredValue53));
            return;
         } else {
            java.io.PrintStream recoveredValue54 = java.lang.System.err;
            java.lang.String recoveredValue55 = "m_gS+XnSoE+Bd\u0016nXo\u0016bX+\u0014%WxU)";
            java.lang.String recoveredValue56 = com.spire.presentation.ShapeAlignmentEnum.spr_u2156__u201C_((java.lang.String)(recoveredValue55));
            ((java.io.PrintStream)(recoveredValue54)).println((java.lang.String)(recoveredValue56));
            java.lang.System.exit((int)(1));
            java.io.FileInputStream recoveredValue59 = new java.io.FileInputStream((java.lang.String)((arg0[1])));
            java.io.FileInputStream recoveredValue60 = recoveredValue59;
            java.io.FileInputStream recoveredValue63 = new java.io.FileInputStream((java.lang.String)((arg0[2])));
            java.io.InputStream recoveredValue64 = com.spire.presentation.packages.sprmxg.spr_u250D__u232B_((java.io.InputStream)(recoveredValue63));
            java.io.InputStream recoveredValue65 = recoveredValue64;
            java.lang.String recoveredValue66 = arg0[1];
            java.lang.String recoveredValue67 = arg0[1];
            int recoveredValue68 = ((java.lang.String)(recoveredValue67)).length();
            int recoveredValue69 = (recoveredValue68 - 4);
            java.lang.String recoveredValue70 = ((java.lang.String)(recoveredValue66)).substring((int)(0), (int)(recoveredValue69));
            com.spire.presentation.packages.sprjsg.spr_u322B__u20E1__u2326_((java.io.InputStream)(recoveredValue60), (java.io.InputStream)(recoveredValue65), (java.lang.String)(recoveredValue70));
            return;
         }
      }
      java.io.PrintStream recoveredValue71 = java.lang.System.err;
      java.lang.String recoveredValue72 = "\u000f\t\u001b\u001d\u001f@Z9\u0016\u001f\u001b\b)\u0013\u001d\u0014\u001f\u001e<\u0013\u0016\u001f*\b\u0015\u0019\u001f\t\t\u0015\bZ!W\tZ\u001c\u0013\u0016\u001fZ\u0011\u001f\u0003\u001c\u0013\u0016\u001fZ\n\u001b\t\t*\u0012\b\u001b\t\u001f'\u0006!W\fZ\t\u0013\u001d<\u0013\u0016\u001fZ\u0011\u001f\u0003<\u0013\u0016\u001f'";
      java.lang.String recoveredValue73 = com.spire.presentation.packages.sprlpb.spr_u2156__u201C_((java.lang.String)(recoveredValue72));
      ((java.io.PrintStream)(recoveredValue71)).println((java.lang.String)(recoveredValue73));
      return;
   }

   private static /* synthetic */ void spr_u2447__u232B_(String arg0, InputStream arg1, OutputStream arg2, char[] arg3, String arg4) throws IOException, NoSuchAlgorithmException, NoSuchProviderException, sprtqg, SignatureException {
        spriyg spriyg2;
        InputStream inputStream;
        int n;
        if (arg4.equals("SHA256")) {
            n = 8;
            inputStream = arg1;
        } else if (arg4.equals("SHA384")) {
            n = 9;
            inputStream = arg1;
        } else if (arg4.equals("SHA512")) {
            n = 10;
            inputStream = arg1;
        } else if (arg4.equals("MD5")) {
            n = 1;
            inputStream = arg1;
        } else if (arg4.equals("RIPEMD160")) {
            n = 3;
            inputStream = arg1;
        } else {
            n = 2;
            inputStream = arg1;
        }
        spriyg spriyg3 = spriyg2 = sprazg.spr_u250A__u2326_((InputStream)inputStream);
        sprmah sprmah2 = spriyg3.spr_u2013__u232C_(new sprqrg().spr_u253B__u2042_("BC").spr_u2513_(arg3));
        sprssg sprssg2 = new sprssg((sprtm)new sprebh(spriyg2.spr_u2157_().spr_u250F_(), n).spr_u253B__u2042_("BC"));
        sprsxg sprsxg2 = new sprsxg();
        sprssg2.spr_u251C__u232B_(1, sprmah2);
        Iterator iterator = spriyg3.spr_u2157_().spr_u2580__u232B_();
        if (iterator.hasNext()) {
            sprsxg2.spr_u2243__u232C_(false, (String)iterator.next());
        }
        sprssg2.spr_u2511__u232C_(sprsxg2.spr_u2023_());
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(arg0));
        sprczl sprczl2 = new sprczl(arg2);
        sprczl2.spr_u2579__u2476_(n);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int n2 = sprjsg.spr_u2589__u2326_(byteArrayOutputStream, bufferedInputStream);
        sprjsg.spr_u2583__u2326_((OutputStream)sprczl2, sprssg2, byteArrayOutputStream.toByteArray());
        if (n2 != -1) {
            do {
                n2 = sprjsg.spr_u2518__u2326_(byteArrayOutputStream, n2, bufferedInputStream);
                sprssg sprssg3 = sprssg2;
                sprssg3.spr_u244A_((byte)13);
                sprssg3.spr_u244A_((byte)10);
                sprjsg.spr_u2583__u2326_((OutputStream)sprczl2, sprssg3, byteArrayOutputStream.toByteArray());
            } while (n2 != -1);
        }
        ((InputStream)bufferedInputStream).close();
        sprczl2.spr_u3004__u2476_();
        sprczl sprczl3 = sprczl2;
        sprjah sprjah2 = new sprjah((OutputStream)sprczl3);
        sprssg2.spr_u2023_().spr_u251C__u2023_((OutputStream)sprjah2);
        sprczl3.close();
    }

   private static void spr_u2583__u2326_(java.io.OutputStream arg0, com.spire.presentation.packages.sprssg arg1, byte[] arg2) throws java.security.SignatureException, java.io.IOException {
      int recoveredValue0 = com.spire.presentation.packages.sprjsg.spr_u2544__u2326_((byte[])(arg2));
      int recoveredValue1 = recoveredValue0;
      if (recoveredValue0 <= 0) {
         int recoveredValue2 = arg2.length;
         ((java.io.OutputStream)(arg0)).write((byte[])(arg2), (int)(0), (int)(recoveredValue2));
         return;
      } else {
         ((com.spire.presentation.packages.sprssg)(arg1)).spr_u2449_((byte[])(arg2), (int)(0), (int)(recoveredValue1));
         int recoveredValue3 = arg2.length;
         ((java.io.OutputStream)(arg0)).write((byte[])(arg2), (int)(0), (int)(recoveredValue3));
         return;
      }
   }

   private static int spr_u2518__u2326_(java.io.ByteArrayOutputStream arg0, int arg1, java.io.InputStream arg2) throws java.io.IOException {
      ((java.io.ByteArrayOutputStream)(arg0)).reset();
      int recoveredValue0 = arg1;
      int recoveredValue1 = (int)(arg1);
      int recoveredValue2 = (int)(recoveredValue0);
      looprecoveredValue3: while (true) {
         ((java.io.ByteArrayOutputStream)(arg0)).write((int)(recoveredValue2));
         if (recoveredValue2 == 13) {
            int recoveredValue4 = com.spire.presentation.packages.sprjsg.spr_u252F__u2326_((java.io.ByteArrayOutputStream)(arg0), (int)(recoveredValue2), (java.io.InputStream)(arg2));
            int recoveredValue5 = recoveredValue4;
            if (recoveredValue2 >= 0) {
               return (int)(recoveredValue5);
            } else {
               int recoveredValue6 = -1;
               return (int)(recoveredValue6);
            }
         } else {
            if (recoveredValue2 != 10) {
               int recoveredValue7 = ((java.io.InputStream)(arg2)).read();
               int recoveredValue8 = recoveredValue7;
               if (recoveredValue7 >= 0) {
                  int recoveredValue9 = (int)(recoveredValue1);
                  int recoveredValue10 = (int)(recoveredValue8);
                  recoveredValue1 = recoveredValue9;
                  recoveredValue2 = recoveredValue10;
                  continue looprecoveredValue3;
               } else {
                  if (recoveredValue8 >= 0) {
                     return (int)(recoveredValue1);
                  } else {
                     int recoveredValue11 = -1;
                     return (int)(recoveredValue11);
                  }
               }
            } else {
               int recoveredValue12 = com.spire.presentation.packages.sprjsg.spr_u252F__u2326_((java.io.ByteArrayOutputStream)(arg0), (int)(recoveredValue2), (java.io.InputStream)(arg2));
               int recoveredValue13 = recoveredValue12;
               if (recoveredValue2 >= 0) {
                  return (int)(recoveredValue13);
               } else {
                  int recoveredValue14 = -1;
                  return (int)(recoveredValue14);
               }
            }
         }
      }
   }

   private static void spr_u322B__u20E1__u2326_(java.io.InputStream arg0, java.io.InputStream arg1, java.lang.String arg2) throws java.lang.Exception {
      com.spire.presentation.packages.spriam recoveredValue1 = new com.spire.presentation.packages.spriam((java.io.InputStream)(arg0));
      com.spire.presentation.packages.spriam recoveredValue2 = recoveredValue1;
      java.io.BufferedOutputStream recoveredValue6 = new java.io.BufferedOutputStream((java.io.OutputStream)((new java.io.FileOutputStream((java.lang.String)(arg2)))));
      java.io.BufferedOutputStream recoveredValue7 = recoveredValue6;
      java.io.ByteArrayOutputStream recoveredValue9 = new java.io.ByteArrayOutputStream();
      java.io.ByteArrayOutputStream recoveredValue10 = recoveredValue9;
      int recoveredValue11 = com.spire.presentation.packages.sprjsg.spr_u2589__u2326_((java.io.ByteArrayOutputStream)(recoveredValue9), (java.io.InputStream)(recoveredValue2));
      int recoveredValue12 = recoveredValue11;
      byte[] recoveredValue13 = com.spire.presentation.packages.sprjsg.spr_u252A__u2326_();
      byte[] recoveredValue14 = recoveredValue13;
      if (recoveredValue12 == -1) {
         if (recoveredValue12 == -1) {
            ((java.io.OutputStream)(recoveredValue7)).close();
            com.spire.presentation.packages.sprryg recoveredValue18 = new com.spire.presentation.packages.sprryg((java.io.InputStream)(arg1), (com.spire.presentation.packages.sprrk)((new com.spire.presentation.packages.sprmwg())));
            com.spire.presentation.packages.sprryg recoveredValue19 = recoveredValue18;
            com.spire.presentation.packages.sprwvg recoveredValue21 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue2));
            java.lang.Object recoveredValue22 = ((com.spire.presentation.packages.sprwvg)(recoveredValue21)).spr_u203C__u232B_();
            com.spire.presentation.packages.sprtvg recoveredValue23 = (com.spire.presentation.packages.sprtvg)((java.lang.Object)(recoveredValue22));
            com.spire.presentation.packages.sprzyg recoveredValue24 = ((com.spire.presentation.packages.sprtvg)(recoveredValue23)).spr_u2534_((int)(0));
            com.spire.presentation.packages.sprzyg recoveredValue25 = recoveredValue24;
            long recoveredValue26 = ((com.spire.presentation.packages.sprzyg)(recoveredValue25)).spr_u2595__u2013_();
            com.spire.presentation.packages.sprvbh recoveredValue27 = ((com.spire.presentation.packages.sprryg)(recoveredValue19)).spr_u2500__u2326_((long)(recoveredValue26));
            com.spire.presentation.packages.sprvbh recoveredValue28 = recoveredValue27;
            com.spire.presentation.packages.spravg recoveredValue30 = new com.spire.presentation.packages.spravg();
            java.lang.String recoveredValue31 = "BC";
            com.spire.presentation.packages.spravg recoveredValue32 = ((com.spire.presentation.packages.spravg)(recoveredValue30)).spr_u253B__u2042_((java.lang.String)(recoveredValue31));
            ((com.spire.presentation.packages.sprzyg)(recoveredValue25)).spr_u322E__u20DE__u232B_((com.spire.presentation.packages.sprqj)(recoveredValue32), (com.spire.presentation.packages.sprvbh)(recoveredValue28));
            java.io.BufferedInputStream recoveredValue36 = new java.io.BufferedInputStream((java.io.InputStream)((new java.io.FileInputStream((java.lang.String)(arg2)))));
            java.io.BufferedInputStream recoveredValue37 = recoveredValue36;
            int recoveredValue38 = com.spire.presentation.packages.sprjsg.spr_u2589__u2326_((java.io.ByteArrayOutputStream)(recoveredValue10), (java.io.InputStream)(recoveredValue37));
            int recoveredValue39 = recoveredValue38;
            byte[] recoveredValue40 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
            com.spire.presentation.packages.sprjsg.spr_u21AE__u232B_((com.spire.presentation.packages.sprzyg)(recoveredValue25), (byte[])(recoveredValue40));
            if (recoveredValue39 == -1) {
               ((java.io.InputStream)(recoveredValue37)).close();
               boolean recoveredValue41 = ((com.spire.presentation.packages.sprzyg)(recoveredValue25)).spr_u2508__u2042_();
               if (!((recoveredValue41 ? 1 : 0) == 0)) {
                  java.io.PrintStream recoveredValue42 = java.lang.System.out;
                  java.lang.String recoveredValue43 = "x_lXjB~Dn\u0016}Sy_m_nR%";
                  java.lang.String recoveredValue44 = com.spire.presentation.ShapeAlignmentEnum.spr_u2156__u201C_((java.lang.String)(recoveredValue43));
                  ((java.io.PrintStream)(recoveredValue42)).println((java.lang.String)(recoveredValue44));
                  return;
               }
               java.io.PrintStream recoveredValue45 = java.lang.System.out;
               java.lang.String recoveredValue46 = "\t\u0013\u001d\u0014\u001b\u000e\u000f\b\u001fZ\f\u001f\b\u0013\u001c\u0013\u0019\u001b\u000e\u0013\u0015\u0014Z\u001c\u001b\u0013\u0016\u001f\u001eT";
               java.lang.String recoveredValue47 = com.spire.presentation.packages.sprlpb.spr_u2156__u201C_((java.lang.String)(recoveredValue46));
               ((java.io.PrintStream)(recoveredValue45)).println((java.lang.String)(recoveredValue47));
               return;
            } else {
               int recoveredValue48 = (int)(recoveredValue39);
               looprecoveredValue49: while (true) {
                  int recoveredValue50 = com.spire.presentation.packages.sprjsg.spr_u2518__u2326_((java.io.ByteArrayOutputStream)(recoveredValue10), (int)(recoveredValue48), (java.io.InputStream)(recoveredValue37));
                  int recoveredValue51 = recoveredValue50;
                  ((com.spire.presentation.packages.sprzyg)(recoveredValue25)).spr_u244A_((byte)((byte)(13)));
                  ((com.spire.presentation.packages.sprzyg)(recoveredValue25)).spr_u244A_((byte)((byte)(10)));
                  byte[] recoveredValue52 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
                  com.spire.presentation.packages.sprjsg.spr_u21AE__u232B_((com.spire.presentation.packages.sprzyg)(recoveredValue25), (byte[])(recoveredValue52));
                  if (recoveredValue50 != -1) {
                     int recoveredValue53 = (int)(recoveredValue51);
                     recoveredValue48 = recoveredValue53;
                     continue looprecoveredValue49;
                  } else {
                     ((java.io.InputStream)(recoveredValue37)).close();
                     boolean recoveredValue54 = ((com.spire.presentation.packages.sprzyg)(recoveredValue25)).spr_u2508__u2042_();
                     if (!((recoveredValue54 ? 1 : 0) == 0)) {
                        java.io.PrintStream recoveredValue55 = java.lang.System.out;
                        java.lang.String recoveredValue56 = "x_lXjB~Dn\u0016}Sy_m_nR%";
                        java.lang.String recoveredValue57 = com.spire.presentation.ShapeAlignmentEnum.spr_u2156__u201C_((java.lang.String)(recoveredValue56));
                        ((java.io.PrintStream)(recoveredValue55)).println((java.lang.String)(recoveredValue57));
                        return;
                     }
                     java.io.PrintStream recoveredValue58 = java.lang.System.out;
                     java.lang.String recoveredValue59 = "\t\u0013\u001d\u0014\u001b\u000e\u000f\b\u001fZ\f\u001f\b\u0013\u001c\u0013\u0019\u001b\u000e\u0013\u0015\u0014Z\u001c\u001b\u0013\u0016\u001f\u001eT";
                     java.lang.String recoveredValue60 = com.spire.presentation.packages.sprlpb.spr_u2156__u201C_((java.lang.String)(recoveredValue59));
                     ((java.io.PrintStream)(recoveredValue58)).println((java.lang.String)(recoveredValue60));
                     return;
                  }
               }
            }
         } else {
            byte[] recoveredValue61 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
            byte[] recoveredValue62 = recoveredValue61;
            int recoveredValue63 = com.spire.presentation.packages.sprjsg.spr_u215F__u2326_((byte[])(recoveredValue62));
            ((java.io.OutputStream)(recoveredValue7)).write((byte[])(recoveredValue62), (int)(0), (int)(recoveredValue63));
            ((java.io.OutputStream)(recoveredValue7)).write((byte[])(recoveredValue14));
            ((java.io.OutputStream)(recoveredValue7)).close();
            com.spire.presentation.packages.sprryg recoveredValue67 = new com.spire.presentation.packages.sprryg((java.io.InputStream)(arg1), (com.spire.presentation.packages.sprrk)((new com.spire.presentation.packages.sprmwg())));
            com.spire.presentation.packages.sprryg recoveredValue68 = recoveredValue67;
            com.spire.presentation.packages.sprwvg recoveredValue70 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue2));
            java.lang.Object recoveredValue71 = ((com.spire.presentation.packages.sprwvg)(recoveredValue70)).spr_u203C__u232B_();
            com.spire.presentation.packages.sprtvg recoveredValue72 = (com.spire.presentation.packages.sprtvg)((java.lang.Object)(recoveredValue71));
            com.spire.presentation.packages.sprzyg recoveredValue73 = ((com.spire.presentation.packages.sprtvg)(recoveredValue72)).spr_u2534_((int)(0));
            com.spire.presentation.packages.sprzyg recoveredValue74 = recoveredValue73;
            long recoveredValue75 = ((com.spire.presentation.packages.sprzyg)(recoveredValue74)).spr_u2595__u2013_();
            com.spire.presentation.packages.sprvbh recoveredValue76 = ((com.spire.presentation.packages.sprryg)(recoveredValue68)).spr_u2500__u2326_((long)(recoveredValue75));
            com.spire.presentation.packages.sprvbh recoveredValue77 = recoveredValue76;
            com.spire.presentation.packages.spravg recoveredValue79 = new com.spire.presentation.packages.spravg();
            java.lang.String recoveredValue80 = "BC";
            com.spire.presentation.packages.spravg recoveredValue81 = ((com.spire.presentation.packages.spravg)(recoveredValue79)).spr_u253B__u2042_((java.lang.String)(recoveredValue80));
            ((com.spire.presentation.packages.sprzyg)(recoveredValue74)).spr_u322E__u20DE__u232B_((com.spire.presentation.packages.sprqj)(recoveredValue81), (com.spire.presentation.packages.sprvbh)(recoveredValue77));
            java.io.BufferedInputStream recoveredValue85 = new java.io.BufferedInputStream((java.io.InputStream)((new java.io.FileInputStream((java.lang.String)(arg2)))));
            java.io.BufferedInputStream recoveredValue86 = recoveredValue85;
            int recoveredValue87 = com.spire.presentation.packages.sprjsg.spr_u2589__u2326_((java.io.ByteArrayOutputStream)(recoveredValue10), (java.io.InputStream)(recoveredValue86));
            int recoveredValue88 = recoveredValue87;
            byte[] recoveredValue89 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
            com.spire.presentation.packages.sprjsg.spr_u21AE__u232B_((com.spire.presentation.packages.sprzyg)(recoveredValue74), (byte[])(recoveredValue89));
            if (recoveredValue88 == -1) {
               ((java.io.InputStream)(recoveredValue86)).close();
               boolean recoveredValue90 = ((com.spire.presentation.packages.sprzyg)(recoveredValue74)).spr_u2508__u2042_();
               if (!((recoveredValue90 ? 1 : 0) == 0)) {
                  java.io.PrintStream recoveredValue91 = java.lang.System.out;
                  java.lang.String recoveredValue92 = "x_lXjB~Dn\u0016}Sy_m_nR%";
                  java.lang.String recoveredValue93 = com.spire.presentation.ShapeAlignmentEnum.spr_u2156__u201C_((java.lang.String)(recoveredValue92));
                  ((java.io.PrintStream)(recoveredValue91)).println((java.lang.String)(recoveredValue93));
                  return;
               }
               java.io.PrintStream recoveredValue94 = java.lang.System.out;
               java.lang.String recoveredValue95 = "\t\u0013\u001d\u0014\u001b\u000e\u000f\b\u001fZ\f\u001f\b\u0013\u001c\u0013\u0019\u001b\u000e\u0013\u0015\u0014Z\u001c\u001b\u0013\u0016\u001f\u001eT";
               java.lang.String recoveredValue96 = com.spire.presentation.packages.sprlpb.spr_u2156__u201C_((java.lang.String)(recoveredValue95));
               ((java.io.PrintStream)(recoveredValue94)).println((java.lang.String)(recoveredValue96));
               return;
            } else {
               int recoveredValue97 = (int)(recoveredValue88);
               looprecoveredValue98: while (true) {
                  int recoveredValue99 = com.spire.presentation.packages.sprjsg.spr_u2518__u2326_((java.io.ByteArrayOutputStream)(recoveredValue10), (int)(recoveredValue97), (java.io.InputStream)(recoveredValue86));
                  int recoveredValue100 = recoveredValue99;
                  ((com.spire.presentation.packages.sprzyg)(recoveredValue74)).spr_u244A_((byte)((byte)(13)));
                  ((com.spire.presentation.packages.sprzyg)(recoveredValue74)).spr_u244A_((byte)((byte)(10)));
                  byte[] recoveredValue101 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
                  com.spire.presentation.packages.sprjsg.spr_u21AE__u232B_((com.spire.presentation.packages.sprzyg)(recoveredValue74), (byte[])(recoveredValue101));
                  if (recoveredValue99 != -1) {
                     int recoveredValue102 = (int)(recoveredValue100);
                     recoveredValue97 = recoveredValue102;
                     continue looprecoveredValue98;
                  } else {
                     ((java.io.InputStream)(recoveredValue86)).close();
                     boolean recoveredValue103 = ((com.spire.presentation.packages.sprzyg)(recoveredValue74)).spr_u2508__u2042_();
                     if (!((recoveredValue103 ? 1 : 0) == 0)) {
                        java.io.PrintStream recoveredValue104 = java.lang.System.out;
                        java.lang.String recoveredValue105 = "x_lXjB~Dn\u0016}Sy_m_nR%";
                        java.lang.String recoveredValue106 = com.spire.presentation.ShapeAlignmentEnum.spr_u2156__u201C_((java.lang.String)(recoveredValue105));
                        ((java.io.PrintStream)(recoveredValue104)).println((java.lang.String)(recoveredValue106));
                        return;
                     }
                     java.io.PrintStream recoveredValue107 = java.lang.System.out;
                     java.lang.String recoveredValue108 = "\t\u0013\u001d\u0014\u001b\u000e\u000f\b\u001fZ\f\u001f\b\u0013\u001c\u0013\u0019\u001b\u000e\u0013\u0015\u0014Z\u001c\u001b\u0013\u0016\u001f\u001eT";
                     java.lang.String recoveredValue109 = com.spire.presentation.packages.sprlpb.spr_u2156__u201C_((java.lang.String)(recoveredValue108));
                     ((java.io.PrintStream)(recoveredValue107)).println((java.lang.String)(recoveredValue109));
                     return;
                  }
               }
            }
         }
      } else {
         boolean recoveredValue110 = ((com.spire.presentation.packages.spriam)(recoveredValue2)).spr_u2122__u2500_();
         if ((recoveredValue110 ? 1 : 0) == 0) {
            if (recoveredValue12 == -1) {
               ((java.io.OutputStream)(recoveredValue7)).close();
               com.spire.presentation.packages.sprryg recoveredValue114 = new com.spire.presentation.packages.sprryg((java.io.InputStream)(arg1), (com.spire.presentation.packages.sprrk)((new com.spire.presentation.packages.sprmwg())));
               com.spire.presentation.packages.sprryg recoveredValue115 = recoveredValue114;
               com.spire.presentation.packages.sprwvg recoveredValue117 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue2));
               java.lang.Object recoveredValue118 = ((com.spire.presentation.packages.sprwvg)(recoveredValue117)).spr_u203C__u232B_();
               com.spire.presentation.packages.sprtvg recoveredValue119 = (com.spire.presentation.packages.sprtvg)((java.lang.Object)(recoveredValue118));
               com.spire.presentation.packages.sprzyg recoveredValue120 = ((com.spire.presentation.packages.sprtvg)(recoveredValue119)).spr_u2534_((int)(0));
               com.spire.presentation.packages.sprzyg recoveredValue121 = recoveredValue120;
               long recoveredValue122 = ((com.spire.presentation.packages.sprzyg)(recoveredValue121)).spr_u2595__u2013_();
               com.spire.presentation.packages.sprvbh recoveredValue123 = ((com.spire.presentation.packages.sprryg)(recoveredValue115)).spr_u2500__u2326_((long)(recoveredValue122));
               com.spire.presentation.packages.sprvbh recoveredValue124 = recoveredValue123;
               com.spire.presentation.packages.spravg recoveredValue126 = new com.spire.presentation.packages.spravg();
               java.lang.String recoveredValue127 = "BC";
               com.spire.presentation.packages.spravg recoveredValue128 = ((com.spire.presentation.packages.spravg)(recoveredValue126)).spr_u253B__u2042_((java.lang.String)(recoveredValue127));
               ((com.spire.presentation.packages.sprzyg)(recoveredValue121)).spr_u322E__u20DE__u232B_((com.spire.presentation.packages.sprqj)(recoveredValue128), (com.spire.presentation.packages.sprvbh)(recoveredValue124));
               java.io.BufferedInputStream recoveredValue132 = new java.io.BufferedInputStream((java.io.InputStream)((new java.io.FileInputStream((java.lang.String)(arg2)))));
               java.io.BufferedInputStream recoveredValue133 = recoveredValue132;
               int recoveredValue134 = com.spire.presentation.packages.sprjsg.spr_u2589__u2326_((java.io.ByteArrayOutputStream)(recoveredValue10), (java.io.InputStream)(recoveredValue133));
               int recoveredValue135 = recoveredValue134;
               byte[] recoveredValue136 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
               com.spire.presentation.packages.sprjsg.spr_u21AE__u232B_((com.spire.presentation.packages.sprzyg)(recoveredValue121), (byte[])(recoveredValue136));
               if (recoveredValue135 == -1) {
                  ((java.io.InputStream)(recoveredValue133)).close();
                  boolean recoveredValue137 = ((com.spire.presentation.packages.sprzyg)(recoveredValue121)).spr_u2508__u2042_();
                  if (!((recoveredValue137 ? 1 : 0) == 0)) {
                     java.io.PrintStream recoveredValue138 = java.lang.System.out;
                     java.lang.String recoveredValue139 = "x_lXjB~Dn\u0016}Sy_m_nR%";
                     java.lang.String recoveredValue140 = com.spire.presentation.ShapeAlignmentEnum.spr_u2156__u201C_((java.lang.String)(recoveredValue139));
                     ((java.io.PrintStream)(recoveredValue138)).println((java.lang.String)(recoveredValue140));
                     return;
                  }
                  java.io.PrintStream recoveredValue141 = java.lang.System.out;
                  java.lang.String recoveredValue142 = "\t\u0013\u001d\u0014\u001b\u000e\u000f\b\u001fZ\f\u001f\b\u0013\u001c\u0013\u0019\u001b\u000e\u0013\u0015\u0014Z\u001c\u001b\u0013\u0016\u001f\u001eT";
                  java.lang.String recoveredValue143 = com.spire.presentation.packages.sprlpb.spr_u2156__u201C_((java.lang.String)(recoveredValue142));
                  ((java.io.PrintStream)(recoveredValue141)).println((java.lang.String)(recoveredValue143));
                  return;
               } else {
                  int recoveredValue144 = (int)(recoveredValue135);
                  looprecoveredValue145: while (true) {
                     int recoveredValue146 = com.spire.presentation.packages.sprjsg.spr_u2518__u2326_((java.io.ByteArrayOutputStream)(recoveredValue10), (int)(recoveredValue144), (java.io.InputStream)(recoveredValue133));
                     int recoveredValue147 = recoveredValue146;
                     ((com.spire.presentation.packages.sprzyg)(recoveredValue121)).spr_u244A_((byte)((byte)(13)));
                     ((com.spire.presentation.packages.sprzyg)(recoveredValue121)).spr_u244A_((byte)((byte)(10)));
                     byte[] recoveredValue148 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
                     com.spire.presentation.packages.sprjsg.spr_u21AE__u232B_((com.spire.presentation.packages.sprzyg)(recoveredValue121), (byte[])(recoveredValue148));
                     if (recoveredValue146 != -1) {
                        int recoveredValue149 = (int)(recoveredValue147);
                        recoveredValue144 = recoveredValue149;
                        continue looprecoveredValue145;
                     } else {
                        ((java.io.InputStream)(recoveredValue133)).close();
                        boolean recoveredValue150 = ((com.spire.presentation.packages.sprzyg)(recoveredValue121)).spr_u2508__u2042_();
                        if (!((recoveredValue150 ? 1 : 0) == 0)) {
                           java.io.PrintStream recoveredValue151 = java.lang.System.out;
                           java.lang.String recoveredValue152 = "x_lXjB~Dn\u0016}Sy_m_nR%";
                           java.lang.String recoveredValue153 = com.spire.presentation.ShapeAlignmentEnum.spr_u2156__u201C_((java.lang.String)(recoveredValue152));
                           ((java.io.PrintStream)(recoveredValue151)).println((java.lang.String)(recoveredValue153));
                           return;
                        }
                        java.io.PrintStream recoveredValue154 = java.lang.System.out;
                        java.lang.String recoveredValue155 = "\t\u0013\u001d\u0014\u001b\u000e\u000f\b\u001fZ\f\u001f\b\u0013\u001c\u0013\u0019\u001b\u000e\u0013\u0015\u0014Z\u001c\u001b\u0013\u0016\u001f\u001eT";
                        java.lang.String recoveredValue156 = com.spire.presentation.packages.sprlpb.spr_u2156__u201C_((java.lang.String)(recoveredValue155));
                        ((java.io.PrintStream)(recoveredValue154)).println((java.lang.String)(recoveredValue156));
                        return;
                     }
                  }
               }
            } else {
               byte[] recoveredValue157 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
               byte[] recoveredValue158 = recoveredValue157;
               int recoveredValue159 = com.spire.presentation.packages.sprjsg.spr_u215F__u2326_((byte[])(recoveredValue158));
               ((java.io.OutputStream)(recoveredValue7)).write((byte[])(recoveredValue158), (int)(0), (int)(recoveredValue159));
               ((java.io.OutputStream)(recoveredValue7)).write((byte[])(recoveredValue14));
               ((java.io.OutputStream)(recoveredValue7)).close();
               com.spire.presentation.packages.sprryg recoveredValue163 = new com.spire.presentation.packages.sprryg((java.io.InputStream)(arg1), (com.spire.presentation.packages.sprrk)((new com.spire.presentation.packages.sprmwg())));
               com.spire.presentation.packages.sprryg recoveredValue164 = recoveredValue163;
               com.spire.presentation.packages.sprwvg recoveredValue166 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue2));
               java.lang.Object recoveredValue167 = ((com.spire.presentation.packages.sprwvg)(recoveredValue166)).spr_u203C__u232B_();
               com.spire.presentation.packages.sprtvg recoveredValue168 = (com.spire.presentation.packages.sprtvg)((java.lang.Object)(recoveredValue167));
               com.spire.presentation.packages.sprzyg recoveredValue169 = ((com.spire.presentation.packages.sprtvg)(recoveredValue168)).spr_u2534_((int)(0));
               com.spire.presentation.packages.sprzyg recoveredValue170 = recoveredValue169;
               long recoveredValue171 = ((com.spire.presentation.packages.sprzyg)(recoveredValue170)).spr_u2595__u2013_();
               com.spire.presentation.packages.sprvbh recoveredValue172 = ((com.spire.presentation.packages.sprryg)(recoveredValue164)).spr_u2500__u2326_((long)(recoveredValue171));
               com.spire.presentation.packages.sprvbh recoveredValue173 = recoveredValue172;
               com.spire.presentation.packages.spravg recoveredValue175 = new com.spire.presentation.packages.spravg();
               java.lang.String recoveredValue176 = "BC";
               com.spire.presentation.packages.spravg recoveredValue177 = ((com.spire.presentation.packages.spravg)(recoveredValue175)).spr_u253B__u2042_((java.lang.String)(recoveredValue176));
               ((com.spire.presentation.packages.sprzyg)(recoveredValue170)).spr_u322E__u20DE__u232B_((com.spire.presentation.packages.sprqj)(recoveredValue177), (com.spire.presentation.packages.sprvbh)(recoveredValue173));
               java.io.BufferedInputStream recoveredValue181 = new java.io.BufferedInputStream((java.io.InputStream)((new java.io.FileInputStream((java.lang.String)(arg2)))));
               java.io.BufferedInputStream recoveredValue182 = recoveredValue181;
               int recoveredValue183 = com.spire.presentation.packages.sprjsg.spr_u2589__u2326_((java.io.ByteArrayOutputStream)(recoveredValue10), (java.io.InputStream)(recoveredValue182));
               int recoveredValue184 = recoveredValue183;
               byte[] recoveredValue185 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
               com.spire.presentation.packages.sprjsg.spr_u21AE__u232B_((com.spire.presentation.packages.sprzyg)(recoveredValue170), (byte[])(recoveredValue185));
               if (recoveredValue184 == -1) {
                  ((java.io.InputStream)(recoveredValue182)).close();
                  boolean recoveredValue186 = ((com.spire.presentation.packages.sprzyg)(recoveredValue170)).spr_u2508__u2042_();
                  if (!((recoveredValue186 ? 1 : 0) == 0)) {
                     java.io.PrintStream recoveredValue187 = java.lang.System.out;
                     java.lang.String recoveredValue188 = "x_lXjB~Dn\u0016}Sy_m_nR%";
                     java.lang.String recoveredValue189 = com.spire.presentation.ShapeAlignmentEnum.spr_u2156__u201C_((java.lang.String)(recoveredValue188));
                     ((java.io.PrintStream)(recoveredValue187)).println((java.lang.String)(recoveredValue189));
                     return;
                  }
                  java.io.PrintStream recoveredValue190 = java.lang.System.out;
                  java.lang.String recoveredValue191 = "\t\u0013\u001d\u0014\u001b\u000e\u000f\b\u001fZ\f\u001f\b\u0013\u001c\u0013\u0019\u001b\u000e\u0013\u0015\u0014Z\u001c\u001b\u0013\u0016\u001f\u001eT";
                  java.lang.String recoveredValue192 = com.spire.presentation.packages.sprlpb.spr_u2156__u201C_((java.lang.String)(recoveredValue191));
                  ((java.io.PrintStream)(recoveredValue190)).println((java.lang.String)(recoveredValue192));
                  return;
               } else {
                  int recoveredValue193 = (int)(recoveredValue184);
                  looprecoveredValue194: while (true) {
                     int recoveredValue195 = com.spire.presentation.packages.sprjsg.spr_u2518__u2326_((java.io.ByteArrayOutputStream)(recoveredValue10), (int)(recoveredValue193), (java.io.InputStream)(recoveredValue182));
                     int recoveredValue196 = recoveredValue195;
                     ((com.spire.presentation.packages.sprzyg)(recoveredValue170)).spr_u244A_((byte)((byte)(13)));
                     ((com.spire.presentation.packages.sprzyg)(recoveredValue170)).spr_u244A_((byte)((byte)(10)));
                     byte[] recoveredValue197 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
                     com.spire.presentation.packages.sprjsg.spr_u21AE__u232B_((com.spire.presentation.packages.sprzyg)(recoveredValue170), (byte[])(recoveredValue197));
                     if (recoveredValue195 != -1) {
                        int recoveredValue198 = (int)(recoveredValue196);
                        recoveredValue193 = recoveredValue198;
                        continue looprecoveredValue194;
                     } else {
                        ((java.io.InputStream)(recoveredValue182)).close();
                        boolean recoveredValue199 = ((com.spire.presentation.packages.sprzyg)(recoveredValue170)).spr_u2508__u2042_();
                        if (!((recoveredValue199 ? 1 : 0) == 0)) {
                           java.io.PrintStream recoveredValue200 = java.lang.System.out;
                           java.lang.String recoveredValue201 = "x_lXjB~Dn\u0016}Sy_m_nR%";
                           java.lang.String recoveredValue202 = com.spire.presentation.ShapeAlignmentEnum.spr_u2156__u201C_((java.lang.String)(recoveredValue201));
                           ((java.io.PrintStream)(recoveredValue200)).println((java.lang.String)(recoveredValue202));
                           return;
                        }
                        java.io.PrintStream recoveredValue203 = java.lang.System.out;
                        java.lang.String recoveredValue204 = "\t\u0013\u001d\u0014\u001b\u000e\u000f\b\u001fZ\f\u001f\b\u0013\u001c\u0013\u0019\u001b\u000e\u0013\u0015\u0014Z\u001c\u001b\u0013\u0016\u001f\u001eT";
                        java.lang.String recoveredValue205 = com.spire.presentation.packages.sprlpb.spr_u2156__u201C_((java.lang.String)(recoveredValue204));
                        ((java.io.PrintStream)(recoveredValue203)).println((java.lang.String)(recoveredValue205));
                        return;
                     }
                  }
               }
            }
         } else {
            byte[] recoveredValue206 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
            byte[] recoveredValue207 = recoveredValue206;
            int recoveredValue208 = com.spire.presentation.packages.sprjsg.spr_u215F__u2326_((byte[])(recoveredValue207));
            ((java.io.OutputStream)(recoveredValue7)).write((byte[])(recoveredValue207), (int)(0), (int)(recoveredValue208));
            ((java.io.OutputStream)(recoveredValue7)).write((byte[])(recoveredValue14));
            int recoveredValue209 = (int)(recoveredValue12);
            byte[] recoveredValue210 = (byte[])(recoveredValue207);
            int recoveredValue211 = (int)(recoveredValue12);
            looprecoveredValue212: while (true) {
               if (recoveredValue211 == -1) {
                  ((java.io.OutputStream)(recoveredValue7)).close();
                  com.spire.presentation.packages.sprryg recoveredValue216 = new com.spire.presentation.packages.sprryg((java.io.InputStream)(arg1), (com.spire.presentation.packages.sprrk)((new com.spire.presentation.packages.sprmwg())));
                  com.spire.presentation.packages.sprryg recoveredValue217 = recoveredValue216;
                  com.spire.presentation.packages.sprwvg recoveredValue219 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue2));
                  java.lang.Object recoveredValue220 = ((com.spire.presentation.packages.sprwvg)(recoveredValue219)).spr_u203C__u232B_();
                  com.spire.presentation.packages.sprtvg recoveredValue221 = (com.spire.presentation.packages.sprtvg)((java.lang.Object)(recoveredValue220));
                  com.spire.presentation.packages.sprzyg recoveredValue222 = ((com.spire.presentation.packages.sprtvg)(recoveredValue221)).spr_u2534_((int)(0));
                  com.spire.presentation.packages.sprzyg recoveredValue223 = recoveredValue222;
                  long recoveredValue224 = ((com.spire.presentation.packages.sprzyg)(recoveredValue223)).spr_u2595__u2013_();
                  com.spire.presentation.packages.sprvbh recoveredValue225 = ((com.spire.presentation.packages.sprryg)(recoveredValue217)).spr_u2500__u2326_((long)(recoveredValue224));
                  com.spire.presentation.packages.sprvbh recoveredValue226 = recoveredValue225;
                  com.spire.presentation.packages.spravg recoveredValue228 = new com.spire.presentation.packages.spravg();
                  java.lang.String recoveredValue229 = "BC";
                  com.spire.presentation.packages.spravg recoveredValue230 = ((com.spire.presentation.packages.spravg)(recoveredValue228)).spr_u253B__u2042_((java.lang.String)(recoveredValue229));
                  ((com.spire.presentation.packages.sprzyg)(recoveredValue223)).spr_u322E__u20DE__u232B_((com.spire.presentation.packages.sprqj)(recoveredValue230), (com.spire.presentation.packages.sprvbh)(recoveredValue226));
                  java.io.BufferedInputStream recoveredValue234 = new java.io.BufferedInputStream((java.io.InputStream)((new java.io.FileInputStream((java.lang.String)(arg2)))));
                  java.io.BufferedInputStream recoveredValue235 = recoveredValue234;
                  int recoveredValue236 = com.spire.presentation.packages.sprjsg.spr_u2589__u2326_((java.io.ByteArrayOutputStream)(recoveredValue10), (java.io.InputStream)(recoveredValue235));
                  int recoveredValue237 = recoveredValue236;
                  byte[] recoveredValue238 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
                  com.spire.presentation.packages.sprjsg.spr_u21AE__u232B_((com.spire.presentation.packages.sprzyg)(recoveredValue223), (byte[])(recoveredValue238));
                  if (recoveredValue237 == -1) {
                     ((java.io.InputStream)(recoveredValue235)).close();
                     boolean recoveredValue239 = ((com.spire.presentation.packages.sprzyg)(recoveredValue223)).spr_u2508__u2042_();
                     if (!((recoveredValue239 ? 1 : 0) == 0)) {
                        java.io.PrintStream recoveredValue240 = java.lang.System.out;
                        java.lang.String recoveredValue241 = "x_lXjB~Dn\u0016}Sy_m_nR%";
                        java.lang.String recoveredValue242 = com.spire.presentation.ShapeAlignmentEnum.spr_u2156__u201C_((java.lang.String)(recoveredValue241));
                        ((java.io.PrintStream)(recoveredValue240)).println((java.lang.String)(recoveredValue242));
                        return;
                     }
                     java.io.PrintStream recoveredValue243 = java.lang.System.out;
                     java.lang.String recoveredValue244 = "\t\u0013\u001d\u0014\u001b\u000e\u000f\b\u001fZ\f\u001f\b\u0013\u001c\u0013\u0019\u001b\u000e\u0013\u0015\u0014Z\u001c\u001b\u0013\u0016\u001f\u001eT";
                     java.lang.String recoveredValue245 = com.spire.presentation.packages.sprlpb.spr_u2156__u201C_((java.lang.String)(recoveredValue244));
                     ((java.io.PrintStream)(recoveredValue243)).println((java.lang.String)(recoveredValue245));
                     return;
                  } else {
                     int recoveredValue246 = (int)(recoveredValue237);
                     looprecoveredValue247: while (true) {
                        int recoveredValue248 = com.spire.presentation.packages.sprjsg.spr_u2518__u2326_((java.io.ByteArrayOutputStream)(recoveredValue10), (int)(recoveredValue246), (java.io.InputStream)(recoveredValue235));
                        int recoveredValue249 = recoveredValue248;
                        ((com.spire.presentation.packages.sprzyg)(recoveredValue223)).spr_u244A_((byte)((byte)(13)));
                        ((com.spire.presentation.packages.sprzyg)(recoveredValue223)).spr_u244A_((byte)((byte)(10)));
                        byte[] recoveredValue250 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
                        com.spire.presentation.packages.sprjsg.spr_u21AE__u232B_((com.spire.presentation.packages.sprzyg)(recoveredValue223), (byte[])(recoveredValue250));
                        if (recoveredValue248 != -1) {
                           int recoveredValue251 = (int)(recoveredValue249);
                           recoveredValue246 = recoveredValue251;
                           continue looprecoveredValue247;
                        } else {
                           ((java.io.InputStream)(recoveredValue235)).close();
                           boolean recoveredValue252 = ((com.spire.presentation.packages.sprzyg)(recoveredValue223)).spr_u2508__u2042_();
                           if (!((recoveredValue252 ? 1 : 0) == 0)) {
                              java.io.PrintStream recoveredValue253 = java.lang.System.out;
                              java.lang.String recoveredValue254 = "x_lXjB~Dn\u0016}Sy_m_nR%";
                              java.lang.String recoveredValue255 = com.spire.presentation.ShapeAlignmentEnum.spr_u2156__u201C_((java.lang.String)(recoveredValue254));
                              ((java.io.PrintStream)(recoveredValue253)).println((java.lang.String)(recoveredValue255));
                              return;
                           }
                           java.io.PrintStream recoveredValue256 = java.lang.System.out;
                           java.lang.String recoveredValue257 = "\t\u0013\u001d\u0014\u001b\u000e\u000f\b\u001fZ\f\u001f\b\u0013\u001c\u0013\u0019\u001b\u000e\u0013\u0015\u0014Z\u001c\u001b\u0013\u0016\u001f\u001eT";
                           java.lang.String recoveredValue258 = com.spire.presentation.packages.sprlpb.spr_u2156__u201C_((java.lang.String)(recoveredValue257));
                           ((java.io.PrintStream)(recoveredValue256)).println((java.lang.String)(recoveredValue258));
                           return;
                        }
                     }
                  }
               } else {
                  boolean recoveredValue259 = ((com.spire.presentation.packages.spriam)(recoveredValue2)).spr_u2122__u2500_();
                  if ((recoveredValue259 ? 1 : 0) == 0) {
                     ((java.io.OutputStream)(recoveredValue7)).close();
                     com.spire.presentation.packages.sprryg recoveredValue263 = new com.spire.presentation.packages.sprryg((java.io.InputStream)(arg1), (com.spire.presentation.packages.sprrk)((new com.spire.presentation.packages.sprmwg())));
                     com.spire.presentation.packages.sprryg recoveredValue264 = recoveredValue263;
                     com.spire.presentation.packages.sprwvg recoveredValue266 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue2));
                     java.lang.Object recoveredValue267 = ((com.spire.presentation.packages.sprwvg)(recoveredValue266)).spr_u203C__u232B_();
                     com.spire.presentation.packages.sprtvg recoveredValue268 = (com.spire.presentation.packages.sprtvg)((java.lang.Object)(recoveredValue267));
                     com.spire.presentation.packages.sprzyg recoveredValue269 = ((com.spire.presentation.packages.sprtvg)(recoveredValue268)).spr_u2534_((int)(0));
                     com.spire.presentation.packages.sprzyg recoveredValue270 = recoveredValue269;
                     long recoveredValue271 = ((com.spire.presentation.packages.sprzyg)(recoveredValue270)).spr_u2595__u2013_();
                     com.spire.presentation.packages.sprvbh recoveredValue272 = ((com.spire.presentation.packages.sprryg)(recoveredValue264)).spr_u2500__u2326_((long)(recoveredValue271));
                     com.spire.presentation.packages.sprvbh recoveredValue273 = recoveredValue272;
                     com.spire.presentation.packages.spravg recoveredValue275 = new com.spire.presentation.packages.spravg();
                     java.lang.String recoveredValue276 = "BC";
                     com.spire.presentation.packages.spravg recoveredValue277 = ((com.spire.presentation.packages.spravg)(recoveredValue275)).spr_u253B__u2042_((java.lang.String)(recoveredValue276));
                     ((com.spire.presentation.packages.sprzyg)(recoveredValue270)).spr_u322E__u20DE__u232B_((com.spire.presentation.packages.sprqj)(recoveredValue277), (com.spire.presentation.packages.sprvbh)(recoveredValue273));
                     java.io.BufferedInputStream recoveredValue281 = new java.io.BufferedInputStream((java.io.InputStream)((new java.io.FileInputStream((java.lang.String)(arg2)))));
                     java.io.BufferedInputStream recoveredValue282 = recoveredValue281;
                     int recoveredValue283 = com.spire.presentation.packages.sprjsg.spr_u2589__u2326_((java.io.ByteArrayOutputStream)(recoveredValue10), (java.io.InputStream)(recoveredValue282));
                     int recoveredValue284 = recoveredValue283;
                     byte[] recoveredValue285 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
                     com.spire.presentation.packages.sprjsg.spr_u21AE__u232B_((com.spire.presentation.packages.sprzyg)(recoveredValue270), (byte[])(recoveredValue285));
                     if (recoveredValue284 == -1) {
                        ((java.io.InputStream)(recoveredValue282)).close();
                        boolean recoveredValue286 = ((com.spire.presentation.packages.sprzyg)(recoveredValue270)).spr_u2508__u2042_();
                        if (!((recoveredValue286 ? 1 : 0) == 0)) {
                           java.io.PrintStream recoveredValue287 = java.lang.System.out;
                           java.lang.String recoveredValue288 = "x_lXjB~Dn\u0016}Sy_m_nR%";
                           java.lang.String recoveredValue289 = com.spire.presentation.ShapeAlignmentEnum.spr_u2156__u201C_((java.lang.String)(recoveredValue288));
                           ((java.io.PrintStream)(recoveredValue287)).println((java.lang.String)(recoveredValue289));
                           return;
                        }
                        java.io.PrintStream recoveredValue290 = java.lang.System.out;
                        java.lang.String recoveredValue291 = "\t\u0013\u001d\u0014\u001b\u000e\u000f\b\u001fZ\f\u001f\b\u0013\u001c\u0013\u0019\u001b\u000e\u0013\u0015\u0014Z\u001c\u001b\u0013\u0016\u001f\u001eT";
                        java.lang.String recoveredValue292 = com.spire.presentation.packages.sprlpb.spr_u2156__u201C_((java.lang.String)(recoveredValue291));
                        ((java.io.PrintStream)(recoveredValue290)).println((java.lang.String)(recoveredValue292));
                        return;
                     } else {
                        int recoveredValue293 = (int)(recoveredValue284);
                        looprecoveredValue294: while (true) {
                           int recoveredValue295 = com.spire.presentation.packages.sprjsg.spr_u2518__u2326_((java.io.ByteArrayOutputStream)(recoveredValue10), (int)(recoveredValue293), (java.io.InputStream)(recoveredValue282));
                           int recoveredValue296 = recoveredValue295;
                           ((com.spire.presentation.packages.sprzyg)(recoveredValue270)).spr_u244A_((byte)((byte)(13)));
                           ((com.spire.presentation.packages.sprzyg)(recoveredValue270)).spr_u244A_((byte)((byte)(10)));
                           byte[] recoveredValue297 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
                           com.spire.presentation.packages.sprjsg.spr_u21AE__u232B_((com.spire.presentation.packages.sprzyg)(recoveredValue270), (byte[])(recoveredValue297));
                           if (recoveredValue295 != -1) {
                              int recoveredValue298 = (int)(recoveredValue296);
                              recoveredValue293 = recoveredValue298;
                              continue looprecoveredValue294;
                           } else {
                              ((java.io.InputStream)(recoveredValue282)).close();
                              boolean recoveredValue299 = ((com.spire.presentation.packages.sprzyg)(recoveredValue270)).spr_u2508__u2042_();
                              if (!((recoveredValue299 ? 1 : 0) == 0)) {
                                 java.io.PrintStream recoveredValue300 = java.lang.System.out;
                                 java.lang.String recoveredValue301 = "x_lXjB~Dn\u0016}Sy_m_nR%";
                                 java.lang.String recoveredValue302 = com.spire.presentation.ShapeAlignmentEnum.spr_u2156__u201C_((java.lang.String)(recoveredValue301));
                                 ((java.io.PrintStream)(recoveredValue300)).println((java.lang.String)(recoveredValue302));
                                 return;
                              }
                              java.io.PrintStream recoveredValue303 = java.lang.System.out;
                              java.lang.String recoveredValue304 = "\t\u0013\u001d\u0014\u001b\u000e\u000f\b\u001fZ\f\u001f\b\u0013\u001c\u0013\u0019\u001b\u000e\u0013\u0015\u0014Z\u001c\u001b\u0013\u0016\u001f\u001eT";
                              java.lang.String recoveredValue305 = com.spire.presentation.packages.sprlpb.spr_u2156__u201C_((java.lang.String)(recoveredValue304));
                              ((java.io.PrintStream)(recoveredValue303)).println((java.lang.String)(recoveredValue305));
                              return;
                           }
                        }
                     }
                  } else {
                     int recoveredValue306 = com.spire.presentation.packages.sprjsg.spr_u2518__u2326_((java.io.ByteArrayOutputStream)(recoveredValue10), (int)(recoveredValue209), (java.io.InputStream)(recoveredValue2));
                     int recoveredValue307 = recoveredValue306;
                     byte[] recoveredValue308 = ((java.io.ByteArrayOutputStream)(recoveredValue10)).toByteArray();
                     byte[] recoveredValue309 = recoveredValue308;
                     int recoveredValue310 = com.spire.presentation.packages.sprjsg.spr_u215F__u2326_((byte[])(recoveredValue309));
                     ((java.io.OutputStream)(recoveredValue7)).write((byte[])(recoveredValue309), (int)(0), (int)(recoveredValue310));
                     ((java.io.OutputStream)(recoveredValue7)).write((byte[])(recoveredValue14));
                     int recoveredValue311 = (int)(recoveredValue307);
                     byte[] recoveredValue312 = (byte[])(recoveredValue309);
                     int recoveredValue313 = (int)(recoveredValue307);
                     recoveredValue209 = recoveredValue311;
                     recoveredValue210 = recoveredValue312;
                     recoveredValue211 = recoveredValue313;
                     continue looprecoveredValue212;
                  }
               }
            }
         }
      }
   }

   private static int spr_u2544__u2326_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 - 1);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(recoveredValue1);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 < 0) {
            int recoveredValue6 = (recoveredValue3 + 1);
            return (int)(recoveredValue6);
         } else {
            byte recoveredValue7 = arg0[recoveredValue3];
            boolean recoveredValue8 = com.spire.presentation.packages.sprjsg.spr_u232E__u232B_((byte)(recoveredValue7));
            if ((recoveredValue8 ? 1 : 0) == 0) {
               int recoveredValue9 = (recoveredValue3 + 1);
               return (int)(recoveredValue9);
            } else {
               int recoveredValue10 = recoveredValue3 + (-1);
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(recoveredValue10);
               recoveredValue3 = recoveredValue11;
               recoveredValue4 = recoveredValue12;
               continue looprecoveredValue5;
            }
         }
      }
   }

   private static int spr_u2589__u2326_(java.io.ByteArrayOutputStream arg0, java.io.InputStream arg1) throws java.io.IOException {
      ((java.io.ByteArrayOutputStream)(arg0)).reset();
      int recoveredValue0 = -1;
      looprecoveredValue1: while (true) {
         int recoveredValue2 = ((java.io.InputStream)(arg1)).read();
         int recoveredValue3 = recoveredValue2;
         if (recoveredValue2 < 0) {
            return (int)(recoveredValue0);
         } else {
            ((java.io.ByteArrayOutputStream)(arg0)).write((int)(recoveredValue3));
            if (recoveredValue3 == 13) {
               int recoveredValue4 = com.spire.presentation.packages.sprjsg.spr_u252F__u2326_((java.io.ByteArrayOutputStream)(arg0), (int)(recoveredValue3), (java.io.InputStream)(arg1));
               int recoveredValue5 = recoveredValue4;
               return (int)(recoveredValue4);
            } else {
               if (recoveredValue3 != 10) {
                  continue looprecoveredValue1;
               } else {
                  int recoveredValue6 = com.spire.presentation.packages.sprjsg.spr_u252F__u2326_((java.io.ByteArrayOutputStream)(arg0), (int)(recoveredValue3), (java.io.InputStream)(arg1));
                  int recoveredValue7 = recoveredValue6;
                  return (int)(recoveredValue6);
               }
            }
         }
      }
   }

   private static boolean spr_u232E__u232B_(byte arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprjsg.spr_u250D__u2326_((byte)(arg0));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         return ((1 & 1) != 0);
      } else {
         if (arg0 == 9) {
            return ((1 & 1) != 0);
         } else {
            if (arg0 != 32) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }

   private static int spr_u252F__u2326_(java.io.ByteArrayOutputStream arg0, int arg1, java.io.InputStream arg2) throws java.io.IOException {
      int recoveredValue0 = ((java.io.InputStream)(arg2)).read();
      int recoveredValue1 = recoveredValue0;
      if (arg1 != 13) {
         return (int)(recoveredValue1);
      } else {
         if (recoveredValue1 != 10) {
            return (int)(recoveredValue1);
         } else {
            ((java.io.ByteArrayOutputStream)(arg0)).write((int)(recoveredValue1));
            int recoveredValue2 = ((java.io.InputStream)(arg2)).read();
            int recoveredValue3 = recoveredValue2;
            return (int)(recoveredValue3);
         }
      }
   }

   private static void spr_u21AE__u232B_(com.spire.presentation.packages.sprzyg arg0, byte[] arg1) throws java.security.SignatureException, java.io.IOException {
      int recoveredValue0 = com.spire.presentation.packages.sprjsg.spr_u2544__u2326_((byte[])(arg1));
      int recoveredValue1 = recoveredValue0;
      if (recoveredValue0 <= 0) {
         return;
      } else {
         ((com.spire.presentation.packages.sprzyg)(arg0)).spr_u2449_((byte[])(arg1), (int)(0), (int)(recoveredValue1));
         return;
      }
   }

   private static int spr_u215F__u2326_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 - 1);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(recoveredValue1);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 < 0) {
            int recoveredValue6 = (recoveredValue3 + 1);
            return (int)(recoveredValue6);
         } else {
            byte recoveredValue7 = arg0[recoveredValue3];
            boolean recoveredValue8 = com.spire.presentation.packages.sprjsg.spr_u232E__u232B_((byte)(recoveredValue7));
            if ((recoveredValue8 ? 1 : 0) == 0) {
               int recoveredValue9 = (recoveredValue3 + 1);
               return (int)(recoveredValue9);
            } else {
               int recoveredValue10 = recoveredValue3 + (-1);
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(recoveredValue10);
               recoveredValue3 = recoveredValue11;
               recoveredValue4 = recoveredValue12;
               continue looprecoveredValue5;
            }
         }
      }
   }

   private static boolean spr_u250D__u2326_(byte arg0) {
      if (arg0 == 13) {
         return ((1 & 1) != 0);
      } else {
         if (arg0 != 10) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private static byte[] spr_u252A__u2326_() {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprkoe.spr_u2508__u222D_();
      java.lang.String recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.lang.String)(recoveredValue0)).length();
      byte[] recoveredValue3 = new byte[recoveredValue2];
      byte[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = recoveredValue4.length;
         if (recoveredValue7 == recoveredValue9) {
            return (byte[])(recoveredValue4);
         } else {
            char recoveredValue10 = ((java.lang.String)(recoveredValue1)).charAt((int)(recoveredValue6));
            byte recoveredValue11 = (byte)(recoveredValue10);
            int recoveredValue12 = recoveredValue6 + (1);
            recoveredValue4[recoveredValue6] = recoveredValue11;
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = (int)(recoveredValue12);
            recoveredValue6 = recoveredValue13;
            recoveredValue7 = recoveredValue14;
            continue looprecoveredValue8;
         }
      }
   }
}
