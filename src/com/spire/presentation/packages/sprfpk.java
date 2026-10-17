package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;

public class sprfpk {
   private static final Long spr_u2022_ = 0L;
   private Long spr_u00AE_;
   private int spr_u00A9_;
   private Long spr_u2019_;
   private final byte[] spr_u00B6_;
   private InputStream spr_u201C_;
   private String spr_u2018_;
   private String spr_u2020_;
   private final sprhp spr_u2026_;
   private long spr_u203C_ = 0L;
   private final sprijk spr_u201D_;
   private final sprvnk spr_u2031_;

   public sprijk spr_u2540__u201D_/* $VF was: spr╀” */() {
      return this.spr_u201D_;
   }

   public sprvnk spr_u2520__u2444_/* $VF was: spr┠⑄ */() {
      return this.spr_u2031_;
   }

   public String spr_u252A__u2446_/* $VF was: spr┪⑆ */(String s) {
      return this.spr_u201D_.spr_u2519__u2444_/* $VF was: spr┙⑄ */(s);
   }

   public String spr_u21C7__u2446_/* $VF was: spr⇇⑆ */(String s) {
      return this.spr_u201D_.spr_u322C__u20DD__u2444_/* $VF was: spr㈬⃝⑄ */(s);
   }

   public sprhp spr_u257A__u2444_/* $VF was: spr╺⑄ */() {
      return this.spr_u2026_;
   }

   public int spr_u2022__u2446_/* $VF was: spr•⑆ */() {
      return this.spr_u00A9_;
   }

   public String spr_u2580__u2444_/* $VF was: spr▀⑄ */(char i) throws IOException {
      int j = 0;

      int k;
      do {
         k = this.spr_u201C_.read();
         int l = j;
         byte b0 = (byte)k;
         j++;
         this.spr_u00B6_[l] = b0;
         if (j >= this.spr_u00B6_.length) {
            throw new IOException(
               new StringBuilder().insert(0, sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00001!\"6&s'6:'t?==1sjs")).append(this.spr_u00B6_.length).toString()
            );
         }
      } while (k != i && k > -1);

      if (k == -1) {
         throw new EOFException();
      } else {
         return new String(this.spr_u00B6_, 0, j).trim();
      }
   }

   public sprfpk(sprvnk sprvnk, sprhp sprhp) throws IOException {
      this.spr_u2031_ = sprvnk;
      this.spr_u2026_ = sprhp;
      if (sprhp instanceof sprgx) {
         this.spr_u00AE_ = ((sprgx)sprhp).spr_u2102__uFEFF__u2014_/* $VF was: sprℂ﻿— */();
      }

      Set set;
      sprfpk sprfpk;
      if (!(set = sprjcf.spr_u2247__u222C_/* $VF was: spr≇∬ */(
               sprlhca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u00010\u000fq\u0011/\u000b-\u0007q\u0012,\u000f0\u0006:\u000eq\u0011:\u0001*\u00106\u0016&L;\u0007=\u00178L:\u0011+"
               )
            ))
            .contains(sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("::#!'"))
         && !set.contains("all")) {
         sprfpk = this;
         this.spr_u201C_ = sprhp.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */();
      } else {
         sprfpk = this;
         this.spr_u201C_ = new sprdok(sprhp.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */(), null);
      }

      this.spr_u201D_ = new sprijk();
      byte[] abyte = new byte[1024];
      boolean flag = true;
      this.spr_u00B6_ = abyte;
      this.spr_u257B__u2444_/* $VF was: spr╻⑄ */();
   }

   public long spr_u2102__uFEFF__u2014_/* $VF was: sprℂ﻿— */() {
      return this.spr_u00AE_ == null ? Long.MAX_VALUE : this.spr_u00AE_;
   }

   public String spr_u2554__u2446_/* $VF was: spr╔⑆ */() {
      return this.spr_u2020_;
   }

   public String spr_u251E__u2446_/* $VF was: spr┞⑆ */() {
      return this.spr_u2018_;
   }

   public InputStream spr_u257E__u2446_/* $VF was: spr╾⑆ */(InputStream inputstream, Long olong) {
      return new sprojk(this, inputstream, olong);
   }

   public InputStream spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() {
      return this.spr_u201C_;
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() throws IOException {
      if (this.spr_u201C_ != null) {
         this.spr_u201C_.close();
      }

      this.spr_u2026_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public Long spr_u2511__u2446_/* $VF was: spr┑⑆ */() {
      String s;
      if ((s = this.spr_u201D_.spr_u322C__u20DD__u2444_/* $VF was: spr㈬⃝⑄ */(sprlhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("!0\f+\u00071\u0016r.:\f8\u00167"))) == null) {
         return null;
      }

      try {
         return Long.parseLong(s);
      } catch (RuntimeException runtimeexception) {
         throw new RuntimeException(
            new StringBuilder()
               .insert(0, sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010;= 6:'t\u001f1=3'<itt"))
               .append(s)
               .append(sprlhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("xB6\f)\u00033\u000b;L\u007f"))
               .append(runtimeexception.getMessage())
               .toString()
         );
      }
   }

   public static long spr_uFE3C__u2446_(sprfpk arg0) {
      return arg0.spr_u203C_;
   }

   public static Long spr_u2103__u2444_(sprfpk arg0) {
      return arg0.spr_u2019_;
   }


    public static  long spr_u254B__u2446_(sprfpk arg0) {
        return arg0.spr_u203C_++;
    }

   private void spr_u257B__u2444_() throws java.io.IOException {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2580__u2444_((char)((char)(32)));
      ((com.spire.presentation.packages.sprfpk)(this)).spr_u2018_ = recoveredValue0;
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2580__u2444_((char)((char)(32)));
      int recoveredValue2 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue1));
      ((com.spire.presentation.packages.sprfpk)(this)).spr_u00A9_ = recoveredValue2;
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2580__u2444_((char)((char)(10)));
      ((com.spire.presentation.packages.sprfpk)(this)).spr_u2020_ = recoveredValue3;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2580__u2444_((char)((char)(10)));
      java.lang.String recoveredValue5 = recoveredValue4;
      java.lang.String recoveredValue6 = (java.lang.String)(recoveredValue5);
      java.lang.String recoveredValue7 = (java.lang.String)(recoveredValue4);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = ((java.lang.String)(recoveredValue7)).length();
         if (recoveredValue9 <= 0) {
            com.spire.presentation.packages.sprijk recoveredValue10 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201D_;
            java.lang.String recoveredValue11 = "\u000b\u0010>\f,\u0004:\u0010r'1\u00010\u00066\f8";
            java.lang.String recoveredValue12 = com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
            java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprijk)(recoveredValue10)).spr_u2519__u2444_((java.lang.String)(recoveredValue12));
            java.lang.String recoveredValue14 = "0<&:817";
            java.lang.String recoveredValue15 = com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
            boolean recoveredValue16 = ((java.lang.String)(recoveredValue13)).equalsIgnoreCase((java.lang.String)(recoveredValue15));
            boolean recoveredValue17 = recoveredValue16;
            joinrecoveredValue18: {
      if ((recoveredValue16 ? 1 : 0) == 0) {
               java.lang.Long recoveredValue19 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2511__u2446_();
               ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_ = recoveredValue19;
               
               break joinrecoveredValue18;
            } else {
               java.lang.Long recoveredValue21 = java.lang.Long.valueOf((long)(0L));
               ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_ = recoveredValue21;
               
               break joinrecoveredValue18;
            }
            }
            int recoveredValue23 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00A9_;
            if (recoveredValue23 == 204) {
               java.lang.Long recoveredValue24 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
               if (recoveredValue24 != null) {
                  int recoveredValue25 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00A9_;
                  if (recoveredValue25 != 204) {
                     java.lang.Long recoveredValue26 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                     if (!(recoveredValue26 != null)) {
                        java.io.IOException recoveredValue30 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(("\u001d;s\u0017<:'1= ~86:4 ;t;1206&}"))))));
                        throw recoveredValue30;
                     }
                     java.lang.Long recoveredValue31 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                     java.lang.Long recoveredValue32 = com.spire.presentation.packages.sprfpk.spr_u2022_;
                     boolean recoveredValue33 = ((java.lang.Long)(recoveredValue31)).equals((java.lang.Object)(recoveredValue32));
                     joinrecoveredValue34: {
               if ((recoveredValue33 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue34;
                     } else {
                        if ((recoveredValue17 ? 1 : 0) != 0) {
                           
                           break joinrecoveredValue34;
                        } else {
                           com.spire.presentation.packages.sprcnk recoveredValue38 = new com.spire.presentation.packages.sprcnk((com.spire.presentation.packages.sprfpk)(this));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue38;
                           
                           break joinrecoveredValue34;
                        }
                     }
                     }
                     java.lang.Long recoveredValue40 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                     long recoveredValue41 = ((java.lang.Long)(recoveredValue40)).longValue();
                     int recoveredValue42 = (recoveredValue41 > 0L ? 1 : recoveredValue41 == 0L ? 0 : -1);
                     if (!(recoveredValue42 >= 0)) {
                        java.io.IOException recoveredValue52 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\f\u0007-\u0014:\u0010\u007f\u0010:\u0016*\u00101\u0007;B1\u00078\u0003+\u000b)\u0007\u007f\u00010\f+\u00071\u0016\u007f\u000e:\f8\u00167X\u007f"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_)))))).toString())));
                        throw recoveredValue52;
                     }
                     java.lang.Long recoveredValue53 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                     if (recoveredValue53 == null) {
                        java.io.InputStream recoveredValue54 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_;
                        java.lang.Long recoveredValue55 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                        java.io.InputStream recoveredValue56 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u257E__u2446_((java.io.InputStream)(recoveredValue54), (java.lang.Long)(recoveredValue55));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue56;
                        joinrecoveredValue57: {
                  if ((recoveredValue17 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue57;
                        } else {
                           com.spire.presentation.packages.sprtjk recoveredValue61 = new com.spire.presentation.packages.sprtjk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue61;
                           
                           break joinrecoveredValue57;
                        }
                        }
                        java.lang.String recoveredValue63 = "base64";
                        java.lang.String recoveredValue64 = "0;= 6:'y'&2: 26&~1=7<0::4";
                        java.lang.String recoveredValue65 = com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(recoveredValue64));
                        java.lang.String recoveredValue66 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u21C7__u2446_((java.lang.String)(recoveredValue65));
                        boolean recoveredValue67 = ((java.lang.String)(recoveredValue63)).equalsIgnoreCase((java.lang.String)(recoveredValue66));
                        if ((recoveredValue67 ? 1 : 0) == 0) {
                           return;
                        } else {
                           if (!((recoveredValue17 ? 1 : 0) == 0)) {
                              com.spire.presentation.packages.sprafk recoveredValue70 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue70;
                              return;
                           }
                           com.spire.presentation.packages.sprafk recoveredValue74 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)), (java.lang.Long)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue74;
                           return;
                        }
                     } else {
                        java.lang.Long recoveredValue75 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                        long recoveredValue76 = ((java.lang.Long)(recoveredValue75)).longValue();
                        java.lang.Long recoveredValue77 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                        long recoveredValue78 = ((java.lang.Long)(recoveredValue77)).longValue();
                        int recoveredValue79 = (recoveredValue76 > recoveredValue78 ? 1 : recoveredValue76 == recoveredValue78 ? 0 : -1);
                        if (!(recoveredValue79 < 0)) {
                           java.io.IOException recoveredValue94 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(("\u0017<:'1= s86:4 ;t?;=36&s ;5=t26 ;?!'1s&657t?=>='ns"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_)))))).append((java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\u007f!0\f+\u00071\u0016r.:\f8\u00167X\u007f"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)))))).toString())));
                           throw recoveredValue94;
                        }
                        java.io.InputStream recoveredValue95 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_;
                        java.lang.Long recoveredValue96 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                        java.io.InputStream recoveredValue97 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u257E__u2446_((java.io.InputStream)(recoveredValue95), (java.lang.Long)(recoveredValue96));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue97;
                        joinrecoveredValue98: {
                  if ((recoveredValue17 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue98;
                        } else {
                           com.spire.presentation.packages.sprtjk recoveredValue102 = new com.spire.presentation.packages.sprtjk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue102;
                           
                           break joinrecoveredValue98;
                        }
                        }
                        java.lang.String recoveredValue104 = "base64";
                        java.lang.String recoveredValue105 = "0;= 6:'y'&2: 26&~1=7<0::4";
                        java.lang.String recoveredValue106 = com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(recoveredValue105));
                        java.lang.String recoveredValue107 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u21C7__u2446_((java.lang.String)(recoveredValue106));
                        boolean recoveredValue108 = ((java.lang.String)(recoveredValue104)).equalsIgnoreCase((java.lang.String)(recoveredValue107));
                        if ((recoveredValue108 ? 1 : 0) == 0) {
                           return;
                        } else {
                           if (!((recoveredValue17 ? 1 : 0) == 0)) {
                              com.spire.presentation.packages.sprafk recoveredValue111 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue111;
                              return;
                           }
                           com.spire.presentation.packages.sprafk recoveredValue115 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)), (java.lang.Long)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue115;
                           return;
                        }
                     }
                  } else {
                     java.lang.Long recoveredValue116 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                     long recoveredValue117 = ((java.lang.Long)(recoveredValue116)).longValue();
                     int recoveredValue118 = (recoveredValue117 > 0L ? 1 : recoveredValue117 == 0L ? 0 : -1);
                     if (!(recoveredValue118 <= 0)) {
                        java.io.IOException recoveredValue122 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\u0018\r+B\u00176\u000b2\u007f\u0011+\u0003+\u0017,BmRkB=\u0017+B\u001c\r1\u0016:\f+O3\u00071\u0005+\n\u007f\\\u007fRq"))))));
                        throw recoveredValue122;
                     }
                     java.lang.Long recoveredValue123 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                     if (!(recoveredValue123 != null)) {
                        java.io.IOException recoveredValue127 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(("\u001d;s\u0017<:'1= ~86:4 ;t;1206&}"))))));
                        throw recoveredValue127;
                     }
                     java.lang.Long recoveredValue128 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                     java.lang.Long recoveredValue129 = com.spire.presentation.packages.sprfpk.spr_u2022_;
                     boolean recoveredValue130 = ((java.lang.Long)(recoveredValue128)).equals((java.lang.Object)(recoveredValue129));
                     joinrecoveredValue131: {
               if ((recoveredValue130 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue131;
                     } else {
                        if ((recoveredValue17 ? 1 : 0) != 0) {
                           
                           break joinrecoveredValue131;
                        } else {
                           com.spire.presentation.packages.sprcnk recoveredValue135 = new com.spire.presentation.packages.sprcnk((com.spire.presentation.packages.sprfpk)(this));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue135;
                           
                           break joinrecoveredValue131;
                        }
                     }
                     }
                     java.lang.Long recoveredValue137 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                     long recoveredValue138 = ((java.lang.Long)(recoveredValue137)).longValue();
                     int recoveredValue139 = (recoveredValue138 > 0L ? 1 : recoveredValue138 == 0L ? 0 : -1);
                     if (!(recoveredValue139 >= 0)) {
                        java.io.IOException recoveredValue149 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\f\u0007-\u0014:\u0010\u007f\u0010:\u0016*\u00101\u0007;B1\u00078\u0003+\u000b)\u0007\u007f\u00010\f+\u00071\u0016\u007f\u000e:\f8\u00167X\u007f"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_)))))).toString())));
                        throw recoveredValue149;
                     }
                     java.lang.Long recoveredValue150 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                     if (recoveredValue150 == null) {
                        java.io.InputStream recoveredValue151 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_;
                        java.lang.Long recoveredValue152 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                        java.io.InputStream recoveredValue153 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u257E__u2446_((java.io.InputStream)(recoveredValue151), (java.lang.Long)(recoveredValue152));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue153;
                        joinrecoveredValue154: {
                  if ((recoveredValue17 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue154;
                        } else {
                           com.spire.presentation.packages.sprtjk recoveredValue158 = new com.spire.presentation.packages.sprtjk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue158;
                           
                           break joinrecoveredValue154;
                        }
                        }
                        java.lang.String recoveredValue160 = "base64";
                        java.lang.String recoveredValue161 = "0;= 6:'y'&2: 26&~1=7<0::4";
                        java.lang.String recoveredValue162 = com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(recoveredValue161));
                        java.lang.String recoveredValue163 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u21C7__u2446_((java.lang.String)(recoveredValue162));
                        boolean recoveredValue164 = ((java.lang.String)(recoveredValue160)).equalsIgnoreCase((java.lang.String)(recoveredValue163));
                        if ((recoveredValue164 ? 1 : 0) == 0) {
                           return;
                        } else {
                           if (!((recoveredValue17 ? 1 : 0) == 0)) {
                              com.spire.presentation.packages.sprafk recoveredValue167 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue167;
                              return;
                           }
                           com.spire.presentation.packages.sprafk recoveredValue171 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)), (java.lang.Long)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue171;
                           return;
                        }
                     } else {
                        java.lang.Long recoveredValue172 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                        long recoveredValue173 = ((java.lang.Long)(recoveredValue172)).longValue();
                        java.lang.Long recoveredValue174 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                        long recoveredValue175 = ((java.lang.Long)(recoveredValue174)).longValue();
                        int recoveredValue176 = (recoveredValue173 > recoveredValue175 ? 1 : recoveredValue173 == recoveredValue175 ? 0 : -1);
                        if (!(recoveredValue176 < 0)) {
                           java.io.IOException recoveredValue191 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(("\u0017<:'1= s86:4 ;t?;=36&s ;5=t26 ;?!'1s&657t?=>='ns"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_)))))).append((java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\u007f!0\f+\u00071\u0016r.:\f8\u00167X\u007f"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)))))).toString())));
                           throw recoveredValue191;
                        }
                        java.io.InputStream recoveredValue192 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_;
                        java.lang.Long recoveredValue193 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                        java.io.InputStream recoveredValue194 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u257E__u2446_((java.io.InputStream)(recoveredValue192), (java.lang.Long)(recoveredValue193));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue194;
                        joinrecoveredValue195: {
                  if ((recoveredValue17 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue195;
                        } else {
                           com.spire.presentation.packages.sprtjk recoveredValue199 = new com.spire.presentation.packages.sprtjk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue199;
                           
                           break joinrecoveredValue195;
                        }
                        }
                        java.lang.String recoveredValue201 = "base64";
                        java.lang.String recoveredValue202 = "0;= 6:'y'&2: 26&~1=7<0::4";
                        java.lang.String recoveredValue203 = com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(recoveredValue202));
                        java.lang.String recoveredValue204 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u21C7__u2446_((java.lang.String)(recoveredValue203));
                        boolean recoveredValue205 = ((java.lang.String)(recoveredValue201)).equalsIgnoreCase((java.lang.String)(recoveredValue204));
                        if ((recoveredValue205 ? 1 : 0) == 0) {
                           return;
                        } else {
                           if (!((recoveredValue17 ? 1 : 0) == 0)) {
                              com.spire.presentation.packages.sprafk recoveredValue208 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue208;
                              return;
                           }
                           com.spire.presentation.packages.sprafk recoveredValue212 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)), (java.lang.Long)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue212;
                           return;
                        }
                     }
                  }
               } else {
                  java.lang.Long recoveredValue213 = java.lang.Long.valueOf((long)(0L));
                  ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_ = recoveredValue213;
                  java.lang.Long recoveredValue214 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                  if (!(recoveredValue214 != null)) {
                     java.io.IOException recoveredValue218 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(("\u001d;s\u0017<:'1= ~86:4 ;t;1206&}"))))));
                     throw recoveredValue218;
                  }
                  java.lang.Long recoveredValue219 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                  java.lang.Long recoveredValue220 = com.spire.presentation.packages.sprfpk.spr_u2022_;
                  boolean recoveredValue221 = ((java.lang.Long)(recoveredValue219)).equals((java.lang.Object)(recoveredValue220));
                  joinrecoveredValue222: {
            if ((recoveredValue221 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue222;
                  } else {
                     if ((recoveredValue17 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue222;
                     } else {
                        com.spire.presentation.packages.sprcnk recoveredValue226 = new com.spire.presentation.packages.sprcnk((com.spire.presentation.packages.sprfpk)(this));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue226;
                        
                        break joinrecoveredValue222;
                     }
                  }
                  }
                  java.lang.Long recoveredValue228 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                  long recoveredValue229 = ((java.lang.Long)(recoveredValue228)).longValue();
                  int recoveredValue230 = (recoveredValue229 > 0L ? 1 : recoveredValue229 == 0L ? 0 : -1);
                  if (!(recoveredValue230 >= 0)) {
                     java.io.IOException recoveredValue240 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\f\u0007-\u0014:\u0010\u007f\u0010:\u0016*\u00101\u0007;B1\u00078\u0003+\u000b)\u0007\u007f\u00010\f+\u00071\u0016\u007f\u000e:\f8\u00167X\u007f"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_)))))).toString())));
                     throw recoveredValue240;
                  }
                  java.lang.Long recoveredValue241 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                  if (recoveredValue241 == null) {
                     java.io.InputStream recoveredValue242 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_;
                     java.lang.Long recoveredValue243 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                     java.io.InputStream recoveredValue244 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u257E__u2446_((java.io.InputStream)(recoveredValue242), (java.lang.Long)(recoveredValue243));
                     ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue244;
                     joinrecoveredValue245: {
               if ((recoveredValue17 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue245;
                     } else {
                        com.spire.presentation.packages.sprtjk recoveredValue249 = new com.spire.presentation.packages.sprtjk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue249;
                        
                        break joinrecoveredValue245;
                     }
                     }
                     java.lang.String recoveredValue251 = "base64";
                     java.lang.String recoveredValue252 = "0;= 6:'y'&2: 26&~1=7<0::4";
                     java.lang.String recoveredValue253 = com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(recoveredValue252));
                     java.lang.String recoveredValue254 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u21C7__u2446_((java.lang.String)(recoveredValue253));
                     boolean recoveredValue255 = ((java.lang.String)(recoveredValue251)).equalsIgnoreCase((java.lang.String)(recoveredValue254));
                     if ((recoveredValue255 ? 1 : 0) == 0) {
                        return;
                     } else {
                        if (!((recoveredValue17 ? 1 : 0) == 0)) {
                           com.spire.presentation.packages.sprafk recoveredValue258 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue258;
                           return;
                        }
                        com.spire.presentation.packages.sprafk recoveredValue262 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)), (java.lang.Long)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue262;
                        return;
                     }
                  } else {
                     java.lang.Long recoveredValue263 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                     long recoveredValue264 = ((java.lang.Long)(recoveredValue263)).longValue();
                     java.lang.Long recoveredValue265 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                     long recoveredValue266 = ((java.lang.Long)(recoveredValue265)).longValue();
                     int recoveredValue267 = (recoveredValue264 > recoveredValue266 ? 1 : recoveredValue264 == recoveredValue266 ? 0 : -1);
                     if (!(recoveredValue267 < 0)) {
                        java.io.IOException recoveredValue282 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(("\u0017<:'1= s86:4 ;t?;=36&s ;5=t26 ;?!'1s&657t?=>='ns"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_)))))).append((java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\u007f!0\f+\u00071\u0016r.:\f8\u00167X\u007f"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)))))).toString())));
                        throw recoveredValue282;
                     }
                     java.io.InputStream recoveredValue283 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_;
                     java.lang.Long recoveredValue284 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                     java.io.InputStream recoveredValue285 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u257E__u2446_((java.io.InputStream)(recoveredValue283), (java.lang.Long)(recoveredValue284));
                     ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue285;
                     joinrecoveredValue286: {
               if ((recoveredValue17 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue286;
                     } else {
                        com.spire.presentation.packages.sprtjk recoveredValue290 = new com.spire.presentation.packages.sprtjk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue290;
                        
                        break joinrecoveredValue286;
                     }
                     }
                     java.lang.String recoveredValue292 = "base64";
                     java.lang.String recoveredValue293 = "0;= 6:'y'&2: 26&~1=7<0::4";
                     java.lang.String recoveredValue294 = com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(recoveredValue293));
                     java.lang.String recoveredValue295 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u21C7__u2446_((java.lang.String)(recoveredValue294));
                     boolean recoveredValue296 = ((java.lang.String)(recoveredValue292)).equalsIgnoreCase((java.lang.String)(recoveredValue295));
                     if ((recoveredValue296 ? 1 : 0) == 0) {
                        return;
                     } else {
                        if (!((recoveredValue17 ? 1 : 0) == 0)) {
                           com.spire.presentation.packages.sprafk recoveredValue299 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue299;
                           return;
                        }
                        com.spire.presentation.packages.sprafk recoveredValue303 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)), (java.lang.Long)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue303;
                        return;
                     }
                  }
               }
            } else {
               int recoveredValue304 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00A9_;
               if (recoveredValue304 != 202) {
                  java.lang.Long recoveredValue305 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                  if (!(recoveredValue305 != null)) {
                     java.io.IOException recoveredValue309 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(("\u001d;s\u0017<:'1= ~86:4 ;t;1206&}"))))));
                     throw recoveredValue309;
                  }
                  java.lang.Long recoveredValue310 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                  java.lang.Long recoveredValue311 = com.spire.presentation.packages.sprfpk.spr_u2022_;
                  boolean recoveredValue312 = ((java.lang.Long)(recoveredValue310)).equals((java.lang.Object)(recoveredValue311));
                  joinrecoveredValue313: {
            if ((recoveredValue312 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue313;
                  } else {
                     if ((recoveredValue17 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue313;
                     } else {
                        com.spire.presentation.packages.sprcnk recoveredValue317 = new com.spire.presentation.packages.sprcnk((com.spire.presentation.packages.sprfpk)(this));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue317;
                        
                        break joinrecoveredValue313;
                     }
                  }
                  }
                  java.lang.Long recoveredValue319 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                  long recoveredValue320 = ((java.lang.Long)(recoveredValue319)).longValue();
                  int recoveredValue321 = (recoveredValue320 > 0L ? 1 : recoveredValue320 == 0L ? 0 : -1);
                  if (!(recoveredValue321 >= 0)) {
                     java.io.IOException recoveredValue331 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\f\u0007-\u0014:\u0010\u007f\u0010:\u0016*\u00101\u0007;B1\u00078\u0003+\u000b)\u0007\u007f\u00010\f+\u00071\u0016\u007f\u000e:\f8\u00167X\u007f"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_)))))).toString())));
                     throw recoveredValue331;
                  }
                  java.lang.Long recoveredValue332 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                  if (recoveredValue332 == null) {
                     java.io.InputStream recoveredValue333 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_;
                     java.lang.Long recoveredValue334 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                     java.io.InputStream recoveredValue335 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u257E__u2446_((java.io.InputStream)(recoveredValue333), (java.lang.Long)(recoveredValue334));
                     ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue335;
                     joinrecoveredValue336: {
               if ((recoveredValue17 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue336;
                     } else {
                        com.spire.presentation.packages.sprtjk recoveredValue340 = new com.spire.presentation.packages.sprtjk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue340;
                        
                        break joinrecoveredValue336;
                     }
                     }
                     java.lang.String recoveredValue342 = "base64";
                     java.lang.String recoveredValue343 = "0;= 6:'y'&2: 26&~1=7<0::4";
                     java.lang.String recoveredValue344 = com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(recoveredValue343));
                     java.lang.String recoveredValue345 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u21C7__u2446_((java.lang.String)(recoveredValue344));
                     boolean recoveredValue346 = ((java.lang.String)(recoveredValue342)).equalsIgnoreCase((java.lang.String)(recoveredValue345));
                     if ((recoveredValue346 ? 1 : 0) == 0) {
                        return;
                     } else {
                        if (!((recoveredValue17 ? 1 : 0) == 0)) {
                           com.spire.presentation.packages.sprafk recoveredValue349 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue349;
                           return;
                        }
                        com.spire.presentation.packages.sprafk recoveredValue353 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)), (java.lang.Long)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue353;
                        return;
                     }
                  } else {
                     java.lang.Long recoveredValue354 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                     long recoveredValue355 = ((java.lang.Long)(recoveredValue354)).longValue();
                     java.lang.Long recoveredValue356 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                     long recoveredValue357 = ((java.lang.Long)(recoveredValue356)).longValue();
                     int recoveredValue358 = (recoveredValue355 > recoveredValue357 ? 1 : recoveredValue355 == recoveredValue357 ? 0 : -1);
                     if (!(recoveredValue358 < 0)) {
                        java.io.IOException recoveredValue373 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(("\u0017<:'1= s86:4 ;t?;=36&s ;5=t26 ;?!'1s&657t?=>='ns"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_)))))).append((java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\u007f!0\f+\u00071\u0016r.:\f8\u00167X\u007f"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)))))).toString())));
                        throw recoveredValue373;
                     }
                     java.io.InputStream recoveredValue374 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_;
                     java.lang.Long recoveredValue375 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                     java.io.InputStream recoveredValue376 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u257E__u2446_((java.io.InputStream)(recoveredValue374), (java.lang.Long)(recoveredValue375));
                     ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue376;
                     joinrecoveredValue377: {
               if ((recoveredValue17 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue377;
                     } else {
                        com.spire.presentation.packages.sprtjk recoveredValue381 = new com.spire.presentation.packages.sprtjk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue381;
                        
                        break joinrecoveredValue377;
                     }
                     }
                     java.lang.String recoveredValue383 = "base64";
                     java.lang.String recoveredValue384 = "0;= 6:'y'&2: 26&~1=7<0::4";
                     java.lang.String recoveredValue385 = com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(recoveredValue384));
                     java.lang.String recoveredValue386 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u21C7__u2446_((java.lang.String)(recoveredValue385));
                     boolean recoveredValue387 = ((java.lang.String)(recoveredValue383)).equalsIgnoreCase((java.lang.String)(recoveredValue386));
                     if ((recoveredValue387 ? 1 : 0) == 0) {
                        return;
                     } else {
                        if (!((recoveredValue17 ? 1 : 0) == 0)) {
                           com.spire.presentation.packages.sprafk recoveredValue390 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue390;
                           return;
                        }
                        com.spire.presentation.packages.sprafk recoveredValue394 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)), (java.lang.Long)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue394;
                        return;
                     }
                  }
               } else {
                  java.lang.Long recoveredValue395 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                  if (recoveredValue395 != null) {
                     int recoveredValue396 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00A9_;
                     if (recoveredValue396 != 204) {
                        java.lang.Long recoveredValue397 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                        if (!(recoveredValue397 != null)) {
                           java.io.IOException recoveredValue401 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(("\u001d;s\u0017<:'1= ~86:4 ;t;1206&}"))))));
                           throw recoveredValue401;
                        }
                        java.lang.Long recoveredValue402 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                        java.lang.Long recoveredValue403 = com.spire.presentation.packages.sprfpk.spr_u2022_;
                        boolean recoveredValue404 = ((java.lang.Long)(recoveredValue402)).equals((java.lang.Object)(recoveredValue403));
                        joinrecoveredValue405: {
                  if ((recoveredValue404 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue405;
                        } else {
                           if ((recoveredValue17 ? 1 : 0) != 0) {
                              
                              break joinrecoveredValue405;
                           } else {
                              com.spire.presentation.packages.sprcnk recoveredValue409 = new com.spire.presentation.packages.sprcnk((com.spire.presentation.packages.sprfpk)(this));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue409;
                              
                              break joinrecoveredValue405;
                           }
                        }
                        }
                        java.lang.Long recoveredValue411 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                        long recoveredValue412 = ((java.lang.Long)(recoveredValue411)).longValue();
                        int recoveredValue413 = (recoveredValue412 > 0L ? 1 : recoveredValue412 == 0L ? 0 : -1);
                        if (!(recoveredValue413 >= 0)) {
                           java.io.IOException recoveredValue423 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\f\u0007-\u0014:\u0010\u007f\u0010:\u0016*\u00101\u0007;B1\u00078\u0003+\u000b)\u0007\u007f\u00010\f+\u00071\u0016\u007f\u000e:\f8\u00167X\u007f"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_)))))).toString())));
                           throw recoveredValue423;
                        }
                        java.lang.Long recoveredValue424 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                        if (recoveredValue424 == null) {
                           java.io.InputStream recoveredValue425 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_;
                           java.lang.Long recoveredValue426 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                           java.io.InputStream recoveredValue427 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u257E__u2446_((java.io.InputStream)(recoveredValue425), (java.lang.Long)(recoveredValue426));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue427;
                           joinrecoveredValue428: {
                     if ((recoveredValue17 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue428;
                           } else {
                              com.spire.presentation.packages.sprtjk recoveredValue432 = new com.spire.presentation.packages.sprtjk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue432;
                              
                              break joinrecoveredValue428;
                           }
                           }
                           java.lang.String recoveredValue434 = "base64";
                           java.lang.String recoveredValue435 = "0;= 6:'y'&2: 26&~1=7<0::4";
                           java.lang.String recoveredValue436 = com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(recoveredValue435));
                           java.lang.String recoveredValue437 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u21C7__u2446_((java.lang.String)(recoveredValue436));
                           boolean recoveredValue438 = ((java.lang.String)(recoveredValue434)).equalsIgnoreCase((java.lang.String)(recoveredValue437));
                           if ((recoveredValue438 ? 1 : 0) == 0) {
                              return;
                           } else {
                              if (!((recoveredValue17 ? 1 : 0) == 0)) {
                                 com.spire.presentation.packages.sprafk recoveredValue441 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                                 ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue441;
                                 return;
                              }
                              com.spire.presentation.packages.sprafk recoveredValue445 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)), (java.lang.Long)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue445;
                              return;
                           }
                        } else {
                           java.lang.Long recoveredValue446 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                           long recoveredValue447 = ((java.lang.Long)(recoveredValue446)).longValue();
                           java.lang.Long recoveredValue448 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                           long recoveredValue449 = ((java.lang.Long)(recoveredValue448)).longValue();
                           int recoveredValue450 = (recoveredValue447 > recoveredValue449 ? 1 : recoveredValue447 == recoveredValue449 ? 0 : -1);
                           if (!(recoveredValue450 < 0)) {
                              java.io.IOException recoveredValue465 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(("\u0017<:'1= s86:4 ;t?;=36&s ;5=t26 ;?!'1s&657t?=>='ns"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_)))))).append((java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\u007f!0\f+\u00071\u0016r.:\f8\u00167X\u007f"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)))))).toString())));
                              throw recoveredValue465;
                           }
                           java.io.InputStream recoveredValue466 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_;
                           java.lang.Long recoveredValue467 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                           java.io.InputStream recoveredValue468 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u257E__u2446_((java.io.InputStream)(recoveredValue466), (java.lang.Long)(recoveredValue467));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue468;
                           joinrecoveredValue469: {
                     if ((recoveredValue17 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue469;
                           } else {
                              com.spire.presentation.packages.sprtjk recoveredValue473 = new com.spire.presentation.packages.sprtjk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue473;
                              
                              break joinrecoveredValue469;
                           }
                           }
                           java.lang.String recoveredValue475 = "base64";
                           java.lang.String recoveredValue476 = "0;= 6:'y'&2: 26&~1=7<0::4";
                           java.lang.String recoveredValue477 = com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(recoveredValue476));
                           java.lang.String recoveredValue478 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u21C7__u2446_((java.lang.String)(recoveredValue477));
                           boolean recoveredValue479 = ((java.lang.String)(recoveredValue475)).equalsIgnoreCase((java.lang.String)(recoveredValue478));
                           if ((recoveredValue479 ? 1 : 0) == 0) {
                              return;
                           } else {
                              if (!((recoveredValue17 ? 1 : 0) == 0)) {
                                 com.spire.presentation.packages.sprafk recoveredValue482 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                                 ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue482;
                                 return;
                              }
                              com.spire.presentation.packages.sprafk recoveredValue486 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)), (java.lang.Long)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue486;
                              return;
                           }
                        }
                     } else {
                        java.lang.Long recoveredValue487 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                        long recoveredValue488 = ((java.lang.Long)(recoveredValue487)).longValue();
                        int recoveredValue489 = (recoveredValue488 > 0L ? 1 : recoveredValue488 == 0L ? 0 : -1);
                        if (!(recoveredValue489 <= 0)) {
                           java.io.IOException recoveredValue493 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\u0018\r+B\u00176\u000b2\u007f\u0011+\u0003+\u0017,BmRkB=\u0017+B\u001c\r1\u0016:\f+O3\u00071\u0005+\n\u007f\\\u007fRq"))))));
                           throw recoveredValue493;
                        }
                        java.lang.Long recoveredValue494 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                        if (!(recoveredValue494 != null)) {
                           java.io.IOException recoveredValue498 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(("\u001d;s\u0017<:'1= ~86:4 ;t;1206&}"))))));
                           throw recoveredValue498;
                        }
                        java.lang.Long recoveredValue499 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                        java.lang.Long recoveredValue500 = com.spire.presentation.packages.sprfpk.spr_u2022_;
                        boolean recoveredValue501 = ((java.lang.Long)(recoveredValue499)).equals((java.lang.Object)(recoveredValue500));
                        joinrecoveredValue502: {
                  if ((recoveredValue501 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue502;
                        } else {
                           if ((recoveredValue17 ? 1 : 0) != 0) {
                              
                              break joinrecoveredValue502;
                           } else {
                              com.spire.presentation.packages.sprcnk recoveredValue506 = new com.spire.presentation.packages.sprcnk((com.spire.presentation.packages.sprfpk)(this));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue506;
                              
                              break joinrecoveredValue502;
                           }
                        }
                        }
                        java.lang.Long recoveredValue508 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                        long recoveredValue509 = ((java.lang.Long)(recoveredValue508)).longValue();
                        int recoveredValue510 = (recoveredValue509 > 0L ? 1 : recoveredValue509 == 0L ? 0 : -1);
                        if (!(recoveredValue510 >= 0)) {
                           java.io.IOException recoveredValue520 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\f\u0007-\u0014:\u0010\u007f\u0010:\u0016*\u00101\u0007;B1\u00078\u0003+\u000b)\u0007\u007f\u00010\f+\u00071\u0016\u007f\u000e:\f8\u00167X\u007f"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_)))))).toString())));
                           throw recoveredValue520;
                        }
                        java.lang.Long recoveredValue521 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                        if (recoveredValue521 == null) {
                           java.io.InputStream recoveredValue522 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_;
                           java.lang.Long recoveredValue523 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                           java.io.InputStream recoveredValue524 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u257E__u2446_((java.io.InputStream)(recoveredValue522), (java.lang.Long)(recoveredValue523));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue524;
                           joinrecoveredValue525: {
                     if ((recoveredValue17 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue525;
                           } else {
                              com.spire.presentation.packages.sprtjk recoveredValue529 = new com.spire.presentation.packages.sprtjk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue529;
                              
                              break joinrecoveredValue525;
                           }
                           }
                           java.lang.String recoveredValue531 = "base64";
                           java.lang.String recoveredValue532 = "0;= 6:'y'&2: 26&~1=7<0::4";
                           java.lang.String recoveredValue533 = com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(recoveredValue532));
                           java.lang.String recoveredValue534 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u21C7__u2446_((java.lang.String)(recoveredValue533));
                           boolean recoveredValue535 = ((java.lang.String)(recoveredValue531)).equalsIgnoreCase((java.lang.String)(recoveredValue534));
                           if ((recoveredValue535 ? 1 : 0) == 0) {
                              return;
                           } else {
                              if (!((recoveredValue17 ? 1 : 0) == 0)) {
                                 com.spire.presentation.packages.sprafk recoveredValue538 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                                 ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue538;
                                 return;
                              }
                              com.spire.presentation.packages.sprafk recoveredValue542 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)), (java.lang.Long)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue542;
                              return;
                           }
                        } else {
                           java.lang.Long recoveredValue543 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                           long recoveredValue544 = ((java.lang.Long)(recoveredValue543)).longValue();
                           java.lang.Long recoveredValue545 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                           long recoveredValue546 = ((java.lang.Long)(recoveredValue545)).longValue();
                           int recoveredValue547 = (recoveredValue544 > recoveredValue546 ? 1 : recoveredValue544 == recoveredValue546 ? 0 : -1);
                           if (!(recoveredValue547 < 0)) {
                              java.io.IOException recoveredValue562 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(("\u0017<:'1= s86:4 ;t?;=36&s ;5=t26 ;?!'1s&657t?=>='ns"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_)))))).append((java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\u007f!0\f+\u00071\u0016r.:\f8\u00167X\u007f"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)))))).toString())));
                              throw recoveredValue562;
                           }
                           java.io.InputStream recoveredValue563 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_;
                           java.lang.Long recoveredValue564 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                           java.io.InputStream recoveredValue565 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u257E__u2446_((java.io.InputStream)(recoveredValue563), (java.lang.Long)(recoveredValue564));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue565;
                           joinrecoveredValue566: {
                     if ((recoveredValue17 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue566;
                           } else {
                              com.spire.presentation.packages.sprtjk recoveredValue570 = new com.spire.presentation.packages.sprtjk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue570;
                              
                              break joinrecoveredValue566;
                           }
                           }
                           java.lang.String recoveredValue572 = "base64";
                           java.lang.String recoveredValue573 = "0;= 6:'y'&2: 26&~1=7<0::4";
                           java.lang.String recoveredValue574 = com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(recoveredValue573));
                           java.lang.String recoveredValue575 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u21C7__u2446_((java.lang.String)(recoveredValue574));
                           boolean recoveredValue576 = ((java.lang.String)(recoveredValue572)).equalsIgnoreCase((java.lang.String)(recoveredValue575));
                           if ((recoveredValue576 ? 1 : 0) == 0) {
                              return;
                           } else {
                              if (!((recoveredValue17 ? 1 : 0) == 0)) {
                                 com.spire.presentation.packages.sprafk recoveredValue579 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                                 ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue579;
                                 return;
                              }
                              com.spire.presentation.packages.sprafk recoveredValue583 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)), (java.lang.Long)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue583;
                              return;
                           }
                        }
                     }
                  } else {
                     java.lang.Long recoveredValue584 = java.lang.Long.valueOf((long)(0L));
                     ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_ = recoveredValue584;
                     java.lang.Long recoveredValue585 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                     if (!(recoveredValue585 != null)) {
                        java.io.IOException recoveredValue589 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(("\u001d;s\u0017<:'1= ~86:4 ;t;1206&}"))))));
                        throw recoveredValue589;
                     }
                     java.lang.Long recoveredValue590 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                     java.lang.Long recoveredValue591 = com.spire.presentation.packages.sprfpk.spr_u2022_;
                     boolean recoveredValue592 = ((java.lang.Long)(recoveredValue590)).equals((java.lang.Object)(recoveredValue591));
                     joinrecoveredValue593: {
               if ((recoveredValue592 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue593;
                     } else {
                        if ((recoveredValue17 ? 1 : 0) != 0) {
                           
                           break joinrecoveredValue593;
                        } else {
                           com.spire.presentation.packages.sprcnk recoveredValue597 = new com.spire.presentation.packages.sprcnk((com.spire.presentation.packages.sprfpk)(this));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue597;
                           
                           break joinrecoveredValue593;
                        }
                     }
                     }
                     java.lang.Long recoveredValue599 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                     long recoveredValue600 = ((java.lang.Long)(recoveredValue599)).longValue();
                     int recoveredValue601 = (recoveredValue600 > 0L ? 1 : recoveredValue600 == 0L ? 0 : -1);
                     if (!(recoveredValue601 >= 0)) {
                        java.io.IOException recoveredValue611 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\f\u0007-\u0014:\u0010\u007f\u0010:\u0016*\u00101\u0007;B1\u00078\u0003+\u000b)\u0007\u007f\u00010\f+\u00071\u0016\u007f\u000e:\f8\u00167X\u007f"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_)))))).toString())));
                        throw recoveredValue611;
                     }
                     java.lang.Long recoveredValue612 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                     if (recoveredValue612 == null) {
                        java.io.InputStream recoveredValue613 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_;
                        java.lang.Long recoveredValue614 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                        java.io.InputStream recoveredValue615 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u257E__u2446_((java.io.InputStream)(recoveredValue613), (java.lang.Long)(recoveredValue614));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue615;
                        joinrecoveredValue616: {
                  if ((recoveredValue17 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue616;
                        } else {
                           com.spire.presentation.packages.sprtjk recoveredValue620 = new com.spire.presentation.packages.sprtjk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue620;
                           
                           break joinrecoveredValue616;
                        }
                        }
                        java.lang.String recoveredValue622 = "base64";
                        java.lang.String recoveredValue623 = "0;= 6:'y'&2: 26&~1=7<0::4";
                        java.lang.String recoveredValue624 = com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(recoveredValue623));
                        java.lang.String recoveredValue625 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u21C7__u2446_((java.lang.String)(recoveredValue624));
                        boolean recoveredValue626 = ((java.lang.String)(recoveredValue622)).equalsIgnoreCase((java.lang.String)(recoveredValue625));
                        if ((recoveredValue626 ? 1 : 0) == 0) {
                           return;
                        } else {
                           if (!((recoveredValue17 ? 1 : 0) == 0)) {
                              com.spire.presentation.packages.sprafk recoveredValue629 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue629;
                              return;
                           }
                           com.spire.presentation.packages.sprafk recoveredValue633 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)), (java.lang.Long)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue633;
                           return;
                        }
                     } else {
                        java.lang.Long recoveredValue634 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_;
                        long recoveredValue635 = ((java.lang.Long)(recoveredValue634)).longValue();
                        java.lang.Long recoveredValue636 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                        long recoveredValue637 = ((java.lang.Long)(recoveredValue636)).longValue();
                        int recoveredValue638 = (recoveredValue635 > recoveredValue637 ? 1 : recoveredValue635 == recoveredValue637 ? 0 : -1);
                        if (!(recoveredValue638 < 0)) {
                           java.io.IOException recoveredValue653 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(("\u0017<:'1= s86:4 ;t?;=36&s ;5=t26 ;?!'1s&657t?=>='ns"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_)))))).append((java.lang.String)((com.spire.presentation.packages.sprlhca.spr_u2156__u201C_((java.lang.String)(("\u007f!0\f+\u00071\u0016r.:\f8\u00167X\u007f"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)))))).toString())));
                           throw recoveredValue653;
                        }
                        java.io.InputStream recoveredValue654 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_;
                        java.lang.Long recoveredValue655 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u00AE_;
                        java.io.InputStream recoveredValue656 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u257E__u2446_((java.io.InputStream)(recoveredValue654), (java.lang.Long)(recoveredValue655));
                        ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue656;
                        joinrecoveredValue657: {
                  if ((recoveredValue17 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue657;
                        } else {
                           com.spire.presentation.packages.sprtjk recoveredValue661 = new com.spire.presentation.packages.sprtjk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue661;
                           
                           break joinrecoveredValue657;
                        }
                        }
                        java.lang.String recoveredValue663 = "base64";
                        java.lang.String recoveredValue664 = "0;= 6:'y'&2: 26&~1=7<0::4";
                        java.lang.String recoveredValue665 = com.spire.presentation.packages.sprrhf.spr_u2156__u201C_((java.lang.String)(recoveredValue664));
                        java.lang.String recoveredValue666 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u21C7__u2446_((java.lang.String)(recoveredValue665));
                        boolean recoveredValue667 = ((java.lang.String)(recoveredValue663)).equalsIgnoreCase((java.lang.String)(recoveredValue666));
                        if ((recoveredValue667 ? 1 : 0) == 0) {
                           return;
                        } else {
                           if (!((recoveredValue17 ? 1 : 0) == 0)) {
                              com.spire.presentation.packages.sprafk recoveredValue670 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)));
                              ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue670;
                              return;
                           }
                           com.spire.presentation.packages.sprafk recoveredValue674 = new com.spire.presentation.packages.sprafk((java.io.InputStream)((((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_)), (java.lang.Long)((((com.spire.presentation.packages.sprfpk)(this)).spr_u2019_)));
                           ((com.spire.presentation.packages.sprfpk)(this)).spr_u201C_ = recoveredValue674;
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue675 = ((java.lang.String)(recoveredValue6)).indexOf((int)(58));
            int recoveredValue676 = recoveredValue675;
            joinrecoveredValue677: {
      if (recoveredValue675 <= -1) {
               
               break joinrecoveredValue677;
            } else {
               java.lang.String recoveredValue679 = ((java.lang.String)(recoveredValue6)).substring((int)(0), (int)(recoveredValue676));
               java.lang.String recoveredValue680 = ((java.lang.String)(recoveredValue679)).trim();
               java.lang.String recoveredValue681 = com.spire.presentation.packages.sprkoe.spr_u2578__u201D_((java.lang.String)(recoveredValue680));
               java.lang.String recoveredValue682 = recoveredValue681;
               com.spire.presentation.packages.sprijk recoveredValue683 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u201D_;
               int recoveredValue684 = (recoveredValue676 + 1);
               java.lang.String recoveredValue685 = ((java.lang.String)(recoveredValue6)).substring((int)(recoveredValue684));
               java.lang.String recoveredValue686 = ((java.lang.String)(recoveredValue685)).trim();
               ((com.spire.presentation.packages.sprijk)(recoveredValue683)).spr_u2533__u2444_((java.lang.String)(recoveredValue682), (java.lang.String)(recoveredValue686));
               
               break joinrecoveredValue677;
            }
            }
            java.lang.String recoveredValue688 = ((com.spire.presentation.packages.sprfpk)(this)).spr_u2580__u2444_((char)((char)(10)));
            java.lang.String recoveredValue689 = recoveredValue688;
            java.lang.String recoveredValue690 = (java.lang.String)(recoveredValue689);
            java.lang.String recoveredValue691 = (java.lang.String)(recoveredValue688);
            recoveredValue6 = recoveredValue690;
            recoveredValue7 = recoveredValue691;
            continue looprecoveredValue8;
         }
      }
   }
}
