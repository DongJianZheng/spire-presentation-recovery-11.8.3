package com.spire.presentation.packages;

import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

public final class sprtfq {
   private final boolean spr_u00B6_;
   public static final sprtfq spr_u201C_ = new sprahq(false).spr_u2535__u2013_/* $VF was: spr┵– */();
   public static final sprtfq spr_u2018_;
   public static final sprtfq spr_u2020_;
   private final boolean spr_u2026_;
   private final String[] spr_u203C_;
   private static final sprbbq[] spr_u201D_;
   private final String[] spr_u2031_;

   public boolean spr_u2013__u2533_/* $VF was: spr–┳ */() {
      return this.spr_u2026_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprtfq)) {
         return false;
      }

      if (object == this) {
         return true;
      }

      sprtfq sprtfq = (sprtfq)object;
      if (this.spr_u00B6_ != sprtfq.spr_u00B6_) {
         return false;
      }

      if (this.spr_u00B6_) {
         if (!Arrays.equals(this.spr_u203C_, sprtfq.spr_u203C_)) {
            return false;
         }

         if (!Arrays.equals(this.spr_u2031_, sprtfq.spr_u2031_)) {
            return false;
         }

         if (this.spr_u2026_ != sprtfq.spr_u2026_) {
            return false;
         }
      }

      return true;
   }

   static {
      sprbbq[] asprbbq = new sprbbq[13];
      boolean flag = true;
      asprbbq[0] = sprbbq.spr_uFE34_;
      asprbbq[1] = sprbbq.spr_u233E_;
      asprbbq[2] = sprbbq.spr_u2444_;
      asprbbq[3] = sprbbq.spr_u2503_;
      asprbbq[4] = sprbbq.spr_u251F_;
      asprbbq[5] = sprbbq.spr_uFE3C_;
      asprbbq[6] = sprbbq.spr_u201C_;
      asprbbq[7] = sprbbq.spr_u2502_;
      asprbbq[8] = sprbbq.spr_u2529_;
      asprbbq[9] = sprbbq.spr_u2042_;
      asprbbq[10] = sprbbq.spr_u2511_;
      asprbbq[11] = sprbbq.spr_u2022_;
      asprbbq[12] = sprbbq.spr_u2327_;
      spr_u201D_ = asprbbq;
      sprahq sprahq = new sprahq(true).spr_u2520__u2533_/* $VF was: spr┠┳ */(spr_u201D_);
      sprfhq[] asprfhq = new sprfhq[3];
      boolean flag1 = true;
      asprfhq[0] = sprfhq.spr_u201D_;
      asprfhq[1] = sprfhq.spr_u2026_;
      asprfhq[2] = sprfhq.spr_u203C_;
      spr_u2018_ = sprahq.spr_u2326__u2533_/* $VF was: spr⌦┳ */(asprfhq).spr_u322F__u20E0__u2534_/* $VF was: spr㈯⃠┴ */(true).spr_u2535__u2013_/* $VF was: spr┵– */();
      sprahq sprahqx = new sprahq(spr_u2018_);
      asprfhq = new sprfhq[1];
      flag1 = true;
      asprfhq[0] = sprfhq.spr_u203C_;
      spr_u2020_ = sprahqx.spr_u2326__u2533_/* $VF was: spr⌦┳ */(asprfhq).spr_u322F__u20E0__u2534_/* $VF was: spr㈯⃠┴ */(true).spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public boolean spr_u2449__u2533_/* $VF was: spr⑉┳ */(SSLSocket sslsocket) {
      if (!this.spr_u00B6_) {
         return false;
      } else {
         return this.spr_u2031_ != null && !spr_u2532__u2534_/* $VF was: spr┲┴ */(this.spr_u2031_, sslsocket.getEnabledProtocols())
            ? false
            : this.spr_u203C_ == null || spr_u2532__u2534_/* $VF was: spr┲┴ */(this.spr_u203C_, sslsocket.getEnabledCipherSuites());
      }
   }

   public List<sprbbq> spr_u252F__u2533_/* $VF was: spr┯┳ */() {
      if (this.spr_u203C_ == null) {
         return null;
      }

      sprbbq[] asprbbq1 = new sprbbq[this.spr_u203C_.length];
      boolean flag = true;
      sprbbq[] asprbbq = asprbbq1;

      int i;
      for (int j = i = 0; j < this.spr_u203C_.length; j = i) {
         int k = i;
         sprbbq sprbbq = com.spire.presentation.packages.sprbbq.spr_u21AE__u2535_/* $VF was: spr↮┵ */(this.spr_u203C_[i]);
         i++;
         asprbbq[k] = sprbbq;
      }

      return sprtpp.spr_u250A__u2535_/* $VF was: spr┊┵ */(asprbbq);
   }

   @Override
   public int hashCode() {
      int i = 17;
      if (this.spr_u00B6_) {
         i = 31 * i + Arrays.hashCode(this.spr_u203C_);
         i = 31 * i + Arrays.hashCode(this.spr_u2031_);
         i = 31 * i + (this.spr_u2026_ ? 0 : 1);
      }

      return i;
   }

   public void spr_u2533__u2533_(javax.net.ssl.SSLSocket arg0, boolean arg1) {
      com.spire.presentation.packages.sprtfq recoveredValue0 = this.spr_u215B__u2534_((javax.net.ssl.SSLSocket)(arg0), (boolean)(arg1));
      com.spire.presentation.packages.sprtfq recoveredValue1 = recoveredValue0;
      java.lang.String[] recoveredValue2 = recoveredValue0.spr_u2031_;
      if (recoveredValue2 == null) {
         java.lang.String[] recoveredValue3 = recoveredValue1.spr_u203C_;
         if (recoveredValue3 == null) {
            return;
         } else {
            java.lang.String[] recoveredValue4 = recoveredValue1.spr_u203C_;
            ((javax.net.ssl.SSLSocket)(arg0)).setEnabledCipherSuites((java.lang.String[])(recoveredValue4));
            return;
         }
      } else {
         java.lang.String[] recoveredValue5 = recoveredValue1.spr_u2031_;
         ((javax.net.ssl.SSLSocket)(arg0)).setEnabledProtocols((java.lang.String[])(recoveredValue5));
         java.lang.String[] recoveredValue6 = recoveredValue1.spr_u203C_;
         if (recoveredValue6 == null) {
            return;
         } else {
            java.lang.String[] recoveredValue7 = recoveredValue1.spr_u203C_;
            ((javax.net.ssl.SSLSocket)(arg0)).setEnabledCipherSuites((java.lang.String[])(recoveredValue7));
            return;
         }
      }
   }

   @Override
   public String toString() {
      if (!this.spr_u00B6_) {
         return sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("/T\u0002U\tX\u0018R\u0003U?K\tXD\u0012");
      }

      String s = this.spr_u203C_ != null ? this.spr_u252F__u2533_/* $VF was: spr┯┳ */().toString() : sproxc.spr_u2156__u201C_/* $VF was: spr⅖“ */(",I\u001bDWM\u0019I\u0015D\u0012L*");
      String s1 = this.spr_u2031_ != null ? this.spr_u2532__u2533_/* $VF was: spr┲┳ */().toString() : sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\rW\u0000\u001b\tU\rY\u0000^\bf");
      return new StringBuilder()
         .insert(0, sproxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0018F\u0019M\u0014\\\u001eG\u0019{\u0007M\u0014\u0000\u0014A\u0007@\u0012Z$]\u001e\\\u0012[J"))
         .append(s)
         .append(sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u001b\u0018W\u001fm\tI\u001fR\u0003U\u001f\u0006"))
         .append(s1)
         .append(sproxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004W[\u0002X\u0007G\u0005\\\u0004|\u001b[2P\u0003M\u0019[\u001eG\u0019[J"))
         .append(this.spr_u2026_)
         .append(")")
         .toString();
   }

   public List<sprfhq> spr_u2532__u2533_/* $VF was: spr┲┳ */() {
      if (this.spr_u2031_ == null) {
         return null;
      }

      sprfhq[] asprfhq1 = new sprfhq[this.spr_u2031_.length];
      boolean flag = true;
      sprfhq[] asprfhq = asprfhq1;

      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
         int k = i;
         sprfhq sprfhq = com.spire.presentation.packages.sprfhq.spr_u21AE__u2535_/* $VF was: spr↮┵ */(this.spr_u2031_[i]);
         i++;
         asprfhq[k] = sprfhq;
      }

      return sprtpp.spr_u250A__u2535_/* $VF was: spr┊┵ */(asprfhq);
   }

   public boolean spr_u222F__u2533_/* $VF was: spr∯┳ */() {
      return this.spr_u00B6_;
   }

   private static boolean spr_u2532__u2534_(String[] arg0, String[] arg1) {
      if (arg0 != null && arg1 != null && arg0.length != 0 && arg1.length != 0) {
         String[] var2 = arg0;
         int var3 = arg0.length;

         int var4;
         for(int var10000 = var4 = 0; var10000 < var3; var10000 = var4) {
            String var5 = var2[var4];
            if (sprtpp.spr_u2514__u252B_(arg1, var5)) {
               return true;
            }

            ++var4;
         }

         return false;
      } else {
         return false;
      }
   }

   private sprtfq(com.spire.presentation.packages.sprahq arg0) {
      super();
      boolean recoveredValue0 = com.spire.presentation.packages.sprahq.spr_u2526__u2533_((com.spire.presentation.packages.sprahq)(arg0));
      this.spr_u00B6_ = recoveredValue0;
      java.lang.String[] recoveredValue1 = com.spire.presentation.packages.sprahq.spr_u2522__u2534_((com.spire.presentation.packages.sprahq)(arg0));
      this.spr_u203C_ = recoveredValue1;
      java.lang.String[] recoveredValue2 = com.spire.presentation.packages.sprahq.spr_u2578__u2533_((com.spire.presentation.packages.sprahq)(arg0));
      this.spr_u2031_ = recoveredValue2;
      boolean recoveredValue3 = com.spire.presentation.packages.sprahq.spr_u257C__u2533_((com.spire.presentation.packages.sprahq)(arg0));
      this.spr_u2026_ = recoveredValue3;
   }

   public sprtfq(com.spire.presentation.packages.sprahq arg0, com.spire.presentation.packages.sprhjq arg1) {
      this((com.spire.presentation.packages.sprahq)(arg0));
   }

   public static java.lang.String[] spr_u2507__u2533_(com.spire.presentation.packages.sprtfq arg0) {
      java.lang.String[] recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }

   public static boolean spr_u2588__u2534_(com.spire.presentation.packages.sprtfq arg0) {
      boolean recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }

   public static boolean spr_u25D0__u2533_(com.spire.presentation.packages.sprtfq arg0) {
      boolean recoveredValue0 = arg0.spr_u00B6_;
      return recoveredValue0;
   }

   public static java.lang.String[] spr_u2581__u2534_(com.spire.presentation.packages.sprtfq arg0) {
      java.lang.String[] recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprtfq spr_u215B__u2534_(javax.net.ssl.SSLSocket arg0, boolean arg1) {
      java.lang.String[] recoveredValue0 = ((com.spire.presentation.packages.sprtfq)(this)).spr_u203C_;
      if (recoveredValue0 == null) {
         java.lang.String[] recoveredValue1 = ((javax.net.ssl.SSLSocket)(arg0)).getEnabledCipherSuites();
         java.lang.String[] recoveredValue2 = recoveredValue1;
         java.lang.String[] recoveredValue3 = ((com.spire.presentation.packages.sprtfq)(this)).spr_u2031_;
         if (recoveredValue3 == null) {
            java.lang.String[] recoveredValue4 = ((javax.net.ssl.SSLSocket)(arg0)).getEnabledProtocols();
            java.lang.String[] recoveredValue5 = recoveredValue4;
            if ((arg1 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprahq recoveredValue7 = new com.spire.presentation.packages.sprahq((com.spire.presentation.packages.sprtfq)(this));
               com.spire.presentation.packages.sprahq recoveredValue8 = ((com.spire.presentation.packages.sprahq)(recoveredValue7)).spr_u2593__u2534_((java.lang.String[])(recoveredValue2));
               com.spire.presentation.packages.sprahq recoveredValue9 = ((com.spire.presentation.packages.sprahq)(recoveredValue8)).spr_u3020__u2534_((java.lang.String[])(recoveredValue5));
               com.spire.presentation.packages.sprtfq recoveredValue10 = ((com.spire.presentation.packages.sprahq)(recoveredValue9)).spr_u2535__u2013_();
               return (com.spire.presentation.packages.sprtfq)(recoveredValue10);
            } else {
               java.lang.String[] recoveredValue11 = ((javax.net.ssl.SSLSocket)(arg0)).getSupportedCipherSuites();
               java.lang.String recoveredValue12 = "o h3}-w y-x'd?x?m";
               java.lang.String recoveredValue13 = com.spire.presentation.packages.sprbrz.spr_u2156__u201C_((java.lang.String)(recoveredValue12));
               boolean recoveredValue14 = com.spire.presentation.packages.sprtpp.spr_u2514__u252B_((java.lang.String[])(recoveredValue11), (java.lang.String)(recoveredValue13));
               if ((recoveredValue14 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprahq recoveredValue16 = new com.spire.presentation.packages.sprahq((com.spire.presentation.packages.sprtfq)(this));
                  com.spire.presentation.packages.sprahq recoveredValue17 = ((com.spire.presentation.packages.sprahq)(recoveredValue16)).spr_u2593__u2534_((java.lang.String[])(recoveredValue2));
                  com.spire.presentation.packages.sprahq recoveredValue18 = ((com.spire.presentation.packages.sprahq)(recoveredValue17)).spr_u3020__u2534_((java.lang.String[])(recoveredValue5));
                  com.spire.presentation.packages.sprtfq recoveredValue19 = ((com.spire.presentation.packages.sprahq)(recoveredValue18)).spr_u2535__u2013_();
                  return (com.spire.presentation.packages.sprtfq)(recoveredValue19);
               } else {
                  java.lang.String recoveredValue20 = "#d$w1i;d5i4c({4{!";
                  java.lang.String recoveredValue21 = com.spire.presentation.packages.sproxc.spr_u2156__u201C_((java.lang.String)(recoveredValue20));
                  java.lang.String[] recoveredValue22 = com.spire.presentation.packages.sprtpp.spr_u00AC__u2534_((java.lang.String[])(recoveredValue2), (java.lang.String)(recoveredValue21));
                  java.lang.String[] recoveredValue23 = recoveredValue22;
                  com.spire.presentation.packages.sprahq recoveredValue25 = new com.spire.presentation.packages.sprahq((com.spire.presentation.packages.sprtfq)(this));
                  com.spire.presentation.packages.sprahq recoveredValue26 = ((com.spire.presentation.packages.sprahq)(recoveredValue25)).spr_u2593__u2534_((java.lang.String[])(recoveredValue23));
                  com.spire.presentation.packages.sprahq recoveredValue27 = ((com.spire.presentation.packages.sprahq)(recoveredValue26)).spr_u3020__u2534_((java.lang.String[])(recoveredValue5));
                  com.spire.presentation.packages.sprtfq recoveredValue28 = ((com.spire.presentation.packages.sprahq)(recoveredValue27)).spr_u2535__u2013_();
                  return (com.spire.presentation.packages.sprtfq)(recoveredValue28);
               }
            }
         } else {
            java.lang.Class recoveredValue29 = java.lang.String.class;
            java.lang.String[] recoveredValue30 = ((com.spire.presentation.packages.sprtfq)(this)).spr_u2031_;
            java.lang.String[] recoveredValue31 = ((javax.net.ssl.SSLSocket)(arg0)).getEnabledProtocols();
            java.lang.Object[] recoveredValue32 = com.spire.presentation.packages.sprtpp.spr_u2154__u2535_((java.lang.Class)(recoveredValue29), (java.lang.Object[])(recoveredValue30), (java.lang.Object[])(recoveredValue31));
            java.lang.String[] recoveredValue33 = (java.lang.String[])((java.lang.Object)(recoveredValue32));
            java.lang.String[] recoveredValue34 = recoveredValue33;
            if ((arg1 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprahq recoveredValue36 = new com.spire.presentation.packages.sprahq((com.spire.presentation.packages.sprtfq)(this));
               com.spire.presentation.packages.sprahq recoveredValue37 = ((com.spire.presentation.packages.sprahq)(recoveredValue36)).spr_u2593__u2534_((java.lang.String[])(recoveredValue2));
               com.spire.presentation.packages.sprahq recoveredValue38 = ((com.spire.presentation.packages.sprahq)(recoveredValue37)).spr_u3020__u2534_((java.lang.String[])(recoveredValue34));
               com.spire.presentation.packages.sprtfq recoveredValue39 = ((com.spire.presentation.packages.sprahq)(recoveredValue38)).spr_u2535__u2013_();
               return (com.spire.presentation.packages.sprtfq)(recoveredValue39);
            } else {
               java.lang.String[] recoveredValue40 = ((javax.net.ssl.SSLSocket)(arg0)).getSupportedCipherSuites();
               java.lang.String recoveredValue41 = "o h3}-w y-x'd?x?m";
               java.lang.String recoveredValue42 = com.spire.presentation.packages.sprbrz.spr_u2156__u201C_((java.lang.String)(recoveredValue41));
               boolean recoveredValue43 = com.spire.presentation.packages.sprtpp.spr_u2514__u252B_((java.lang.String[])(recoveredValue40), (java.lang.String)(recoveredValue42));
               if ((recoveredValue43 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprahq recoveredValue45 = new com.spire.presentation.packages.sprahq((com.spire.presentation.packages.sprtfq)(this));
                  com.spire.presentation.packages.sprahq recoveredValue46 = ((com.spire.presentation.packages.sprahq)(recoveredValue45)).spr_u2593__u2534_((java.lang.String[])(recoveredValue2));
                  com.spire.presentation.packages.sprahq recoveredValue47 = ((com.spire.presentation.packages.sprahq)(recoveredValue46)).spr_u3020__u2534_((java.lang.String[])(recoveredValue34));
                  com.spire.presentation.packages.sprtfq recoveredValue48 = ((com.spire.presentation.packages.sprahq)(recoveredValue47)).spr_u2535__u2013_();
                  return (com.spire.presentation.packages.sprtfq)(recoveredValue48);
               } else {
                  java.lang.String recoveredValue49 = "#d$w1i;d5i4c({4{!";
                  java.lang.String recoveredValue50 = com.spire.presentation.packages.sproxc.spr_u2156__u201C_((java.lang.String)(recoveredValue49));
                  java.lang.String[] recoveredValue51 = com.spire.presentation.packages.sprtpp.spr_u00AC__u2534_((java.lang.String[])(recoveredValue2), (java.lang.String)(recoveredValue50));
                  java.lang.String[] recoveredValue52 = recoveredValue51;
                  com.spire.presentation.packages.sprahq recoveredValue54 = new com.spire.presentation.packages.sprahq((com.spire.presentation.packages.sprtfq)(this));
                  com.spire.presentation.packages.sprahq recoveredValue55 = ((com.spire.presentation.packages.sprahq)(recoveredValue54)).spr_u2593__u2534_((java.lang.String[])(recoveredValue52));
                  com.spire.presentation.packages.sprahq recoveredValue56 = ((com.spire.presentation.packages.sprahq)(recoveredValue55)).spr_u3020__u2534_((java.lang.String[])(recoveredValue34));
                  com.spire.presentation.packages.sprtfq recoveredValue57 = ((com.spire.presentation.packages.sprahq)(recoveredValue56)).spr_u2535__u2013_();
                  return (com.spire.presentation.packages.sprtfq)(recoveredValue57);
               }
            }
         }
      } else {
         java.lang.Class recoveredValue58 = java.lang.String.class;
         java.lang.String[] recoveredValue59 = ((com.spire.presentation.packages.sprtfq)(this)).spr_u203C_;
         java.lang.String[] recoveredValue60 = ((javax.net.ssl.SSLSocket)(arg0)).getEnabledCipherSuites();
         java.lang.Object[] recoveredValue61 = com.spire.presentation.packages.sprtpp.spr_u2154__u2535_((java.lang.Class)(recoveredValue58), (java.lang.Object[])(recoveredValue59), (java.lang.Object[])(recoveredValue60));
         java.lang.String[] recoveredValue62 = (java.lang.String[])((java.lang.Object)(recoveredValue61));
         java.lang.String[] recoveredValue63 = recoveredValue62;
         java.lang.String[] recoveredValue64 = ((com.spire.presentation.packages.sprtfq)(this)).spr_u2031_;
         if (recoveredValue64 == null) {
            java.lang.String[] recoveredValue65 = ((javax.net.ssl.SSLSocket)(arg0)).getEnabledProtocols();
            java.lang.String[] recoveredValue66 = recoveredValue65;
            if ((arg1 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprahq recoveredValue68 = new com.spire.presentation.packages.sprahq((com.spire.presentation.packages.sprtfq)(this));
               com.spire.presentation.packages.sprahq recoveredValue69 = ((com.spire.presentation.packages.sprahq)(recoveredValue68)).spr_u2593__u2534_((java.lang.String[])(recoveredValue63));
               com.spire.presentation.packages.sprahq recoveredValue70 = ((com.spire.presentation.packages.sprahq)(recoveredValue69)).spr_u3020__u2534_((java.lang.String[])(recoveredValue66));
               com.spire.presentation.packages.sprtfq recoveredValue71 = ((com.spire.presentation.packages.sprahq)(recoveredValue70)).spr_u2535__u2013_();
               return (com.spire.presentation.packages.sprtfq)(recoveredValue71);
            } else {
               java.lang.String[] recoveredValue72 = ((javax.net.ssl.SSLSocket)(arg0)).getSupportedCipherSuites();
               java.lang.String recoveredValue73 = "o h3}-w y-x'd?x?m";
               java.lang.String recoveredValue74 = com.spire.presentation.packages.sprbrz.spr_u2156__u201C_((java.lang.String)(recoveredValue73));
               boolean recoveredValue75 = com.spire.presentation.packages.sprtpp.spr_u2514__u252B_((java.lang.String[])(recoveredValue72), (java.lang.String)(recoveredValue74));
               if ((recoveredValue75 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprahq recoveredValue77 = new com.spire.presentation.packages.sprahq((com.spire.presentation.packages.sprtfq)(this));
                  com.spire.presentation.packages.sprahq recoveredValue78 = ((com.spire.presentation.packages.sprahq)(recoveredValue77)).spr_u2593__u2534_((java.lang.String[])(recoveredValue63));
                  com.spire.presentation.packages.sprahq recoveredValue79 = ((com.spire.presentation.packages.sprahq)(recoveredValue78)).spr_u3020__u2534_((java.lang.String[])(recoveredValue66));
                  com.spire.presentation.packages.sprtfq recoveredValue80 = ((com.spire.presentation.packages.sprahq)(recoveredValue79)).spr_u2535__u2013_();
                  return (com.spire.presentation.packages.sprtfq)(recoveredValue80);
               } else {
                  java.lang.String recoveredValue81 = "#d$w1i;d5i4c({4{!";
                  java.lang.String recoveredValue82 = com.spire.presentation.packages.sproxc.spr_u2156__u201C_((java.lang.String)(recoveredValue81));
                  java.lang.String[] recoveredValue83 = com.spire.presentation.packages.sprtpp.spr_u00AC__u2534_((java.lang.String[])(recoveredValue63), (java.lang.String)(recoveredValue82));
                  java.lang.String[] recoveredValue84 = recoveredValue83;
                  com.spire.presentation.packages.sprahq recoveredValue86 = new com.spire.presentation.packages.sprahq((com.spire.presentation.packages.sprtfq)(this));
                  com.spire.presentation.packages.sprahq recoveredValue87 = ((com.spire.presentation.packages.sprahq)(recoveredValue86)).spr_u2593__u2534_((java.lang.String[])(recoveredValue84));
                  com.spire.presentation.packages.sprahq recoveredValue88 = ((com.spire.presentation.packages.sprahq)(recoveredValue87)).spr_u3020__u2534_((java.lang.String[])(recoveredValue66));
                  com.spire.presentation.packages.sprtfq recoveredValue89 = ((com.spire.presentation.packages.sprahq)(recoveredValue88)).spr_u2535__u2013_();
                  return (com.spire.presentation.packages.sprtfq)(recoveredValue89);
               }
            }
         } else {
            java.lang.Class recoveredValue90 = java.lang.String.class;
            java.lang.String[] recoveredValue91 = ((com.spire.presentation.packages.sprtfq)(this)).spr_u2031_;
            java.lang.String[] recoveredValue92 = ((javax.net.ssl.SSLSocket)(arg0)).getEnabledProtocols();
            java.lang.Object[] recoveredValue93 = com.spire.presentation.packages.sprtpp.spr_u2154__u2535_((java.lang.Class)(recoveredValue90), (java.lang.Object[])(recoveredValue91), (java.lang.Object[])(recoveredValue92));
            java.lang.String[] recoveredValue94 = (java.lang.String[])((java.lang.Object)(recoveredValue93));
            java.lang.String[] recoveredValue95 = recoveredValue94;
            if ((arg1 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprahq recoveredValue97 = new com.spire.presentation.packages.sprahq((com.spire.presentation.packages.sprtfq)(this));
               com.spire.presentation.packages.sprahq recoveredValue98 = ((com.spire.presentation.packages.sprahq)(recoveredValue97)).spr_u2593__u2534_((java.lang.String[])(recoveredValue63));
               com.spire.presentation.packages.sprahq recoveredValue99 = ((com.spire.presentation.packages.sprahq)(recoveredValue98)).spr_u3020__u2534_((java.lang.String[])(recoveredValue95));
               com.spire.presentation.packages.sprtfq recoveredValue100 = ((com.spire.presentation.packages.sprahq)(recoveredValue99)).spr_u2535__u2013_();
               return (com.spire.presentation.packages.sprtfq)(recoveredValue100);
            } else {
               java.lang.String[] recoveredValue101 = ((javax.net.ssl.SSLSocket)(arg0)).getSupportedCipherSuites();
               java.lang.String recoveredValue102 = "o h3}-w y-x'd?x?m";
               java.lang.String recoveredValue103 = com.spire.presentation.packages.sprbrz.spr_u2156__u201C_((java.lang.String)(recoveredValue102));
               boolean recoveredValue104 = com.spire.presentation.packages.sprtpp.spr_u2514__u252B_((java.lang.String[])(recoveredValue101), (java.lang.String)(recoveredValue103));
               if ((recoveredValue104 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprahq recoveredValue106 = new com.spire.presentation.packages.sprahq((com.spire.presentation.packages.sprtfq)(this));
                  com.spire.presentation.packages.sprahq recoveredValue107 = ((com.spire.presentation.packages.sprahq)(recoveredValue106)).spr_u2593__u2534_((java.lang.String[])(recoveredValue63));
                  com.spire.presentation.packages.sprahq recoveredValue108 = ((com.spire.presentation.packages.sprahq)(recoveredValue107)).spr_u3020__u2534_((java.lang.String[])(recoveredValue95));
                  com.spire.presentation.packages.sprtfq recoveredValue109 = ((com.spire.presentation.packages.sprahq)(recoveredValue108)).spr_u2535__u2013_();
                  return (com.spire.presentation.packages.sprtfq)(recoveredValue109);
               } else {
                  java.lang.String recoveredValue110 = "#d$w1i;d5i4c({4{!";
                  java.lang.String recoveredValue111 = com.spire.presentation.packages.sproxc.spr_u2156__u201C_((java.lang.String)(recoveredValue110));
                  java.lang.String[] recoveredValue112 = com.spire.presentation.packages.sprtpp.spr_u00AC__u2534_((java.lang.String[])(recoveredValue63), (java.lang.String)(recoveredValue111));
                  java.lang.String[] recoveredValue113 = recoveredValue112;
                  com.spire.presentation.packages.sprahq recoveredValue115 = new com.spire.presentation.packages.sprahq((com.spire.presentation.packages.sprtfq)(this));
                  com.spire.presentation.packages.sprahq recoveredValue116 = ((com.spire.presentation.packages.sprahq)(recoveredValue115)).spr_u2593__u2534_((java.lang.String[])(recoveredValue113));
                  com.spire.presentation.packages.sprahq recoveredValue117 = ((com.spire.presentation.packages.sprahq)(recoveredValue116)).spr_u3020__u2534_((java.lang.String[])(recoveredValue95));
                  com.spire.presentation.packages.sprtfq recoveredValue118 = ((com.spire.presentation.packages.sprahq)(recoveredValue117)).spr_u2535__u2013_();
                  return (com.spire.presentation.packages.sprtfq)(recoveredValue118);
               }
            }
         }
      }
   }
}
