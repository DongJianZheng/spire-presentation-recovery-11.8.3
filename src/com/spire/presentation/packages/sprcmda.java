package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdwy;
import com.spire.presentation.packages.sprhmda;
import com.spire.presentation.packages.spriez;
import com.spire.presentation.packages.sprilda;
import com.spire.presentation.packages.sprngk;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwba;
import com.spire.presentation.packages.sprzka;
import java.util.Stack;

public class sprcmda {
   private static final sprusca spr_u2021_;
   private Stack spr_u2022_;
   private sprwba spr_u00AE_;
   private boolean spr_u00A9_;
   private String spr_u2019_;
   private boolean spr_u00B6_;
   private Stack spr_u201C_ = new Stack();
   private sprilda spr_u2018_;
   private StringBuilder spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private spriez spr_u201D_;
   private char[] spr_u2031_;

   public sprcmda() {
      this.spr_u2022_ = new Stack();
      this.spr_u2020_ = new StringBuilder(200);
      char[] achar = new char[30];
      boolean flag = true;
      this.spr_u2031_ = achar;
      this.spr_u2018_ = new sprilda(null);
      this.spr_u2026_ = 1;
   }

   public String spr_u253F__u215B_/* $VF was: spr┿⅛ */() {
      int i = 0;
      if (this.spr_u2579__u2506_/* $VF was: spr╹┆ */() >= 0 && this.spr_u2513__u215C_/* $VF was: spr┓⅜ */((char)this.spr_u2579__u2506_/* $VF was: spr╹┆ */(), true)) {
         int j;
         int k = j = this.spr_u2579__u2506_/* $VF was: spr╹┆ */();

         while (true) {
            if (k < 0) {
               k = i;
               break;
            }

            char c0 = (char)j;
            if (!this.spr_u2513__u215C_/* $VF was: spr┓⅜ */(c0, false)) {
               k = i;
               break;
            }

            if (i == this.spr_u2031_.length) {
               char[] achar1 = new char[i * 2];
               boolean flag = true;
               char[] achar = achar1;
               sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(achar), 0, i);
               this.spr_u2031_ = achar1;
            }

            this.spr_u2031_[i++] = c0;
            this.spr_u00A7_/* $VF was: spr§ */();
            j = this.spr_u2579__u2506_/* $VF was: spr╹┆ */();
            k = j;
         }

         if (k == 0) {
            throw this.spr_u251A__u2019_/* $VF was: spr┚’ */(sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("48\u000e0\u0006y:\u0014.y\f8\u000f<B0\u0011y\u0007!\u0012<\u0001-\u0007=L"));
         } else {
            return new String(this.spr_u2031_, 0, i);
         }
      } else {
         throw this.spr_u251A__u2019_/* $VF was: spr┚’ */(
            sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */(")o=\u0002\u001fC\u001cGQQ\u0005C\u0003VQA\u0019C\u0003C\u0012V\u0014PQK\u0002\u0002\u0014Z\u0001G\u0012V\u0014F_")
         );
      }
   }

   public void spr_u222D__u215C_/* $VF was: spr∭⅜ */() {
      this.spr_u3028__u215B_/* $VF was: spr〨⅛ */(false);
   }

   public void spr_u2122__u215C_/* $VF was: spr™⅜ */(int i) {
      int j;
      if ((j = this.spr_u00A7_/* $VF was: spr§ */()) < 0) {
         throw this.spr_u2592__u215B_/* $VF was: spr▒⅛ */();
      }

      if (j != i) {
         String s = sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u001a)\u0007:\u0016<\u0006yE\"R$Ey\u0000,\u0016y\u00056\u0016y\u0019h\u001f");
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = (char)i;
         aobject[1] = (char)j;
         throw this.spr_u251A__u2019_/* $VF was: spr┚’ */(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   public void spr_u3028__u215B_/* $VF was: spr〨⅛ */(boolean i) {
      label26:
      while (true) {
         sprcmda sprcmda = this;

         while (true) {
            switch (sprcmda.spr_u2579__u2506_/* $VF was: spr╹┆ */()) {
               case 9:
               case 10:
               case 13:
               case 32:

                  this.spr_u00A7_/* $VF was: spr§ */();
                  if (!i) {
                     continue label26;
                  }

                  i = false;
                  sprcmda = this;
                  break;
               default:
                  if (i) {
                     throw this.spr_u251A__u2019_/* $VF was: spr┚’ */(
                        sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("51\u000b-\u0007*\u00128\u0001<B0\u0011y\u0007!\u0012<\u0001-\u0007=L")
                     );
                  }

                  return;
            }
         }
      }
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010O\u0001");
      astring[1] = sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u00176\u0016");
      astring[2] = sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0001M\u0002");
      astring[3] = "lt";
      astring[4] = sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u0016");
      spr_u2021_ = new sprusca(astring);
   }

   public void spr_u2327__u215C_/* $VF was: spr⌧⅜ */() {
      if (this.spr_u2538__u215C_/* $VF was: spr┸⅜ */(this.spr_u2579__u2506_/* $VF was: spr╹┆ */())) {
         if (this.spr_u2020_.length() == 0) {
            this.spr_u00A9_ = true;
         }

         this.spr_u254B__u215B_/* $VF was: spr╋⅛ */();
      }

      if (this.spr_u2579__u2506_/* $VF was: spr╹┆ */() != 60) {
         this.spr_u253A__u215B_/* $VF was: spr┺⅛ */();
      } else {
         this.spr_u00A7_/* $VF was: spr§ */();
         switch (this.spr_u2579__u2506_/* $VF was: spr╹┆ */()) {
            case 33:

               this.spr_u00A7_/* $VF was: spr§ */();
               if (this.spr_u2579__u2506_/* $VF was: spr╹┆ */() == 91) {
                  this.spr_u00A7_/* $VF was: spr§ */();
                  if (!sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("2f0v0").equals(this.spr_u253F__u215B_/* $VF was: spr┿⅛ */())) {
                     throw this.spr_u251A__u2019_/* $VF was: spr┚’ */(
                        sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\f/\u00035\u000b=B=\u0007:\u000e8\u00108\u00160\r7B4\u0003+\t,\u0012")
                     );
                  }

                  this.spr_u2122__u215C_/* $VF was: spr™⅜ */(91);
                  this.spr_u253C__u215C_/* $VF was: spr┼⅜ */();
                  return;
               } else if (this.spr_u2579__u2506_/* $VF was: spr╹┆ */() == 45) {
                  this.spr_u2582__u215B_/* $VF was: spr▂⅛ */();
                  return;
               } else {
                  if (!sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("5m2v(r4").equals(this.spr_u253F__u215B_/* $VF was: spr┿⅛ */())) {
                     throw this.spr_u251A__u2019_/* $VF was: spr┚’ */(
                        sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("+7\u00148\u000e0\u0006y\u0006<\u00015\u0003+\u0003-\u000b6\fy\u000f8\u00102\u0017)L")
                     );
                  }

                  throw this.spr_u251A__u2019_/* $VF was: spr┚’ */(
                     sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "%J\u0018QQR\u0010P\u0002G\u0003\u0002\u0015M\u0014QQL\u001eVQQ\u0004R\u0001M\u0003VQF\u001eA\u0004O\u0014L\u0005\u0002\u0005[\u0001G_"
                     )
                  );
               }
            case 47:
               this.spr_u2502__u215B_/* $VF was: spr│⅛ */();
               if (this.spr_u201C_.size() == 0) {
                  throw this.spr_u2592__u215B_/* $VF was: spr▒⅛ */();
               } else {
                  this.spr_u00A7_/* $VF was: spr§ */();
                  String s4 = this.spr_u253F__u215B_/* $VF was: spr┿⅛ */();
                  this.spr_u222D__u215C_/* $VF was: spr∭⅜ */();
                  String s2 = (String)this.spr_u201C_.pop();
                  this.spr_u2022_.pop();
                  String s6;
                  if (this.spr_u2022_.size() > 0) {
                     this.spr_u2019_ = (String)this.spr_u2022_.peek();
                     s6 = s4;
                  } else {
                     this.spr_u2019_ = null;
                     s6 = s4;
                  }

                  if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s6, s2)) {
                     String s7 = sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "g\u001fFQV\u0010EQO\u0018Q\u001cC\u0005A\u0019\u0018QG\tR\u0014A\u0005G\u0015\u0002\n\u0012\f\u0002\u0013W\u0005\u0002\u0017M\u0004L\u0015\u0002\n\u0013\f"
                     );
                     Object[] aobject = new Object[2];
                     boolean flag = true;
                     aobject[0] = s2;
                     aobject[1] = s4;
                     throw this.spr_u251A__u2019_/* $VF was: spr┚’ */(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s7, aobject));
                  }

                  this.spr_u00AE_.spr_u2031__u2019_/* $VF was: spr‱’ */(s4);
                  this.spr_u2122__u215C_/* $VF was: spr™⅜ */(62);
                  return;
               }
            case 63:
               this.spr_u2502__u215B_/* $VF was: spr│⅛ */();
               this.spr_u00A7_/* $VF was: spr§ */();
               String s3 = this.spr_u253F__u215B_/* $VF was: spr┿⅛ */();
               this.spr_u222D__u215C_/* $VF was: spr∭⅜ */();
               String s1 = "";
               sprcmda sprcmdax;
               if (this.spr_u2579__u2506_/* $VF was: spr╹┆ */() != 63) {
                  String s5 = s1;

                  while (true) {
                     s1 = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s5, this.spr_u2505__u215C_/* $VF was: spr┅⅜ */('?', false));
                     if (this.spr_u2579__u2506_/* $VF was: spr╹┆ */() == 62) {
                        sprcmdax = this;
                        break;
                     }

                     s5 = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s1, sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("]"));
                  }
               } else {
                  sprcmdax = this;
               }

               sprcmdax.spr_u00AE_.spr_u2155__u2018_/* $VF was: spr⅕‘ */(s3, s1);
               this.spr_u2122__u215C_/* $VF was: spr™⅜ */(62);
               return;
            default:
               sprcmda sprcmda = this;
               this.spr_u2502__u215B_/* $VF was: spr│⅛ */();
               String s = this.spr_u253F__u215B_/* $VF was: spr┿⅛ */();

               while (sprcmda.spr_u2579__u2506_/* $VF was: spr╹┆ */() != 62 && this.spr_u2579__u2506_/* $VF was: spr╹┆ */() != 47) {
                  sprcmda = this;
                  this.spr_u258B__u215C_/* $VF was: spr▋⅜ */(this.spr_u2018_);
               }

               this.spr_u00AE_.spr_u2582__u2018_/* $VF was: spr▂‘ */(s, this.spr_u2018_);
               this.spr_u2018_.spr_u222D_/* $VF was: spr∭ */();
               this.spr_u222D__u215C_/* $VF was: spr∭⅜ */();
               if (this.spr_u2579__u2506_/* $VF was: spr╹┆ */() == 47) {
                  this.spr_u00A7_/* $VF was: spr§ */();
                  sprcmda = this;
                  this.spr_u00AE_.spr_u2031__u2019_/* $VF was: spr‱’ */(s);
               } else {
                  sprcmda = this;
                  this.spr_u201C_.push(s);
                  this.spr_u2022_.push(this.spr_u2019_);
               }

               sprcmda.spr_u2122__u215C_/* $VF was: spr™⅜ */(62);
         }
      }
   }

   public void spr_u252D__u215D_/* $VF was: spr┭⅝ */(spriez spriez, sprwba sprwba) {
      sprcmda sprcmda = this;
      this.spr_u201D_ = spriez;
      this.spr_u00AE_ = sprwba;
      sprwba.spr_u253C__u2019_/* $VF was: spr┼’ */(this);

      while (sprcmda.spr_u2579__u2506_/* $VF was: spr╹┆ */() >= 0) {
         sprcmda = this;
         this.spr_u2327__u215C_/* $VF was: spr⌧⅜ */();
      }

      this.spr_u2502__u215B_/* $VF was: spr│⅛ */();
      if (this.spr_u201C_.size() > 0) {
         String s = sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("+7\u0011,\u0004?\u000b:\u000b<\f-B:\u000e6\u0011<B-\u0003>Xy\u0019i\u001f");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = this.spr_u201C_.peek();
         throw this.spr_u251A__u2019_/* $VF was: spr┚’ */(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }

      sprwba.spr_u2449__u2019_/* $VF was: spr⑉’ */(this);
      this.spr_u2502__u2159_/* $VF was: spr│⅙ */();
   }

   private int spr_u2579__u2506_() {
      return this.spr_u201D_.spr_u2579__u2506_();
   }

   private int spr_u00A7_() {
      int var1;
      if ((var1 = this.spr_u201D_.spr_u00A7_()) == 10) {
         this.spr_u00B6_ = true;
      }

      if (this.spr_u00B6_) {
         ++this.spr_u2026_;
         this.spr_u00B6_ = false;
         this.spr_u203C_ = 1;
         return var1;
      } else {
         ++this.spr_u203C_;
         return var1;
      }
   }

   private RuntimeException spr_u251A__u2019_(String arg0) {
      return new sprhmda(arg0, this.spr_u2026_, this.spr_u203C_);
   }

   private void spr_u2502__u215B_() {
      if (this.spr_u2020_.length() != 0) {
         sprcmda var10000;
         if (this.spr_u00A9_) {
            var10000 = this;
            this.spr_u00AE_.spr_u2538__u2018_(this.spr_u2020_.toString());
         } else {
            var10000 = this;
            this.spr_u00AE_.spr_u2019__u2019_(this.spr_u2020_.toString());
         }

         var10000.spr_u2020_.setLength(0);
         this.spr_u00A9_ = false;
      }
   }

   private /* synthetic */ boolean spr_u2513__u215C_(char arg0, boolean arg1) {
        switch (arg0) {
            case ':': 
            case '_': {
                return true;
            }
            case '-': 
            case '.': {
                return !arg1;
            }
        }
        if (arg0 > '\u0100') {
            switch (arg0) {
                case '\u0559': 
                case '\u06e5': 
                case '\u06e6': {
                    return true;
                }
            }
            if ('\u02bb' <= arg0 && arg0 <= '\u02c1') {
                return true;
            }
        }
        switch (Character.getType(arg0)) {
            case 1: 
            case 2: 
            case 3: 
            case 5: 
            case 10: {
                return true;
            }
            case 4: 
            case 6: 
            case 7: 
            case 8: 
            case 9: {
                return !arg1;
            }
        }
        return false;
    }

   private /* synthetic */ RuntimeException spr_u2592__u215B_() {
        Object[] objectArray = new Object[1];
        objectArray[0] = "";
        return this.spr_u251A__u2019_(sprraia.spr_u215C__u2031__uFEFF__u2014_((String)sprngk.spr_u2156__u201C_((String)"w\u001fG\tR\u0014A\u0005G\u0015\u0002\u0014L\u0015\u0002\u001eDQQ\u0005P\u0014C\u001c\fQg\u001dG\u001cG\u001fVQQ\u0005C\u0012IQA\u001eL\u0005G\u001fVQK\u0002\u0002\n\u0012\f"), (Object[])objectArray));
    }

   private void spr_u2502__u2159_() {
      this.spr_u2026_ = 1;
      this.spr_u203C_ = 0;
      this.spr_u00AE_ = null;
      this.spr_u201D_ = null;
      java.util.Stack recoveredValue4 = this.spr_u201C_;
      ((java.util.Stack)(recoveredValue4)).clear();
      java.util.Stack recoveredValue6 = this.spr_u2022_;
      ((java.util.Stack)(recoveredValue6)).clear();
      com.spire.presentation.packages.sprilda recoveredValue8 = this.spr_u2018_;
      ((com.spire.presentation.packages.sprilda)(recoveredValue8)).spr_u222D_();
      java.lang.StringBuilder recoveredValue10 = this.spr_u2020_;
      ((java.lang.StringBuilder)(recoveredValue10)).setLength((int)(0));
      this.spr_u2019_ = null;
      this.spr_u00A9_ = false;
      return;
   }

   private java.lang.String spr_u2505__u215C_(char arg0, boolean arg1) {
      looprecoveredValue0: while (true) {
         int recoveredValue1 = this.spr_u2579__u2506_();
         if (recoveredValue1 >= 0) {
            int recoveredValue2 = this.spr_u00A7_();
            char recoveredValue3 = (char)(recoveredValue2);
            char recoveredValue4 = recoveredValue3;
            if (recoveredValue3 != arg0) {
               if ((arg1 ? 1 : 0) == 0) {
                  java.lang.StringBuilder recoveredValue5 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u2020_;
                  java.lang.StringBuilder recoveredValue6 = ((java.lang.StringBuilder)(recoveredValue5)).append((char)(recoveredValue4));
                  continue looprecoveredValue0;
               } else {
                  if (recoveredValue4 != 38) {
                     java.lang.StringBuilder recoveredValue7 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u2020_;
                     java.lang.StringBuilder recoveredValue8 = ((java.lang.StringBuilder)(recoveredValue7)).append((char)(recoveredValue4));
                     continue looprecoveredValue0;
                  } else {
                     this.spr_u2023__u215C_();
                     continue looprecoveredValue0;
                  }
               }
            } else {
               java.lang.StringBuilder recoveredValue9 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u2020_;
               java.lang.String recoveredValue10 = ((java.lang.StringBuilder)(recoveredValue9)).toString();
               java.lang.String recoveredValue11 = recoveredValue10;
               java.lang.StringBuilder recoveredValue12 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u2020_;
               ((java.lang.StringBuilder)(recoveredValue12)).setLength((int)(0));
               return (java.lang.String)(recoveredValue10);
            }
         } else {
            java.lang.RuntimeException recoveredValue13 = this.spr_u2592__u215B_();
            throw recoveredValue13;
         }
      }
   }

   private void spr_u2582__u215B_() {
      ((com.spire.presentation.packages.sprcmda)(this)).spr_u2122__u215C_((int)(45));
      ((com.spire.presentation.packages.sprcmda)(this)).spr_u2122__u215C_((int)(45));
      com.spire.presentation.packages.sprcmda recoveredValue0 = (com.spire.presentation.packages.sprcmda)(this);
      looprecoveredValue1: while (true) {
         int recoveredValue2 = recoveredValue0.spr_u00A7_();
         if (recoveredValue2 == 45) {
            int recoveredValue3 = this.spr_u00A7_();
            if (recoveredValue3 == 45) {
               int recoveredValue4 = this.spr_u00A7_();
               if (!(recoveredValue4 == 62)) {
                  java.lang.String recoveredValue5 = "\u0005\\\u000fV\u0002\u0018QQL\u001eVQC\u001dN\u001eU\u0014FQK\u001fQ\u0018F\u0014\u0002\u0012M\u001cO\u0014L\u0005\u0002\u001cC\u0003I\u0004R_";
                  java.lang.String recoveredValue6 = com.spire.presentation.packages.sprngk.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
                  java.lang.RuntimeException recoveredValue7 = this.spr_u251A__u2019_((java.lang.String)(recoveredValue6));
                  throw recoveredValue7;
               }
               return;
            } else {
               com.spire.presentation.packages.sprcmda recoveredValue8 = (com.spire.presentation.packages.sprcmda)(this);
               recoveredValue0 = recoveredValue8;
               continue looprecoveredValue1;
            }
         } else {
            com.spire.presentation.packages.sprcmda recoveredValue9 = (com.spire.presentation.packages.sprcmda)(this);
            recoveredValue0 = recoveredValue9;
            continue looprecoveredValue1;
         }
      }
   }

   private void spr_u253C__u215C_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      looprecoveredValue2: while (true) {
         int recoveredValue3 = this.spr_u2579__u2506_();
         if (recoveredValue3 >= 0) {
            int recoveredValue4 = this.spr_u00A7_();
            char recoveredValue5 = (char)(recoveredValue4);
            char recoveredValue6 = recoveredValue5;
            if (recoveredValue5 != 93) {
               if (recoveredValue6 != 62) {
                  int recoveredValue7 = 0;
                  int recoveredValue8 = (int)(recoveredValue7);
                  int recoveredValue9 = (int)(0);
                  looprecoveredValue10: while (true) {
                     if (recoveredValue9 >= recoveredValue1) {
                        int recoveredValue11 = 0;
                        java.lang.StringBuilder recoveredValue12 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u2020_;
                        java.lang.StringBuilder recoveredValue13 = ((java.lang.StringBuilder)(recoveredValue12)).append((char)(recoveredValue6));
                        int recoveredValue14 = (int)(recoveredValue11);
                        recoveredValue1 = recoveredValue14;
                        continue looprecoveredValue2;
                     } else {
                        int recoveredValue15 = recoveredValue8 + (1);
                        java.lang.StringBuilder recoveredValue16 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u2020_;
                        java.lang.StringBuilder recoveredValue17 = ((java.lang.StringBuilder)(recoveredValue16)).append((char)((char)(93)));
                        int recoveredValue18 = (int)(recoveredValue15);
                        int recoveredValue19 = (int)(recoveredValue15);
                        recoveredValue8 = recoveredValue18;
                        recoveredValue9 = recoveredValue19;
                        continue looprecoveredValue10;
                     }
                  }
               } else {
                  if (recoveredValue1 <= 1) {
                     int recoveredValue20 = 0;
                     int recoveredValue21 = (int)(recoveredValue20);
                     int recoveredValue22 = (int)(0);
                     looprecoveredValue23: while (true) {
                        if (recoveredValue22 >= recoveredValue1) {
                           int recoveredValue24 = 0;
                           java.lang.StringBuilder recoveredValue25 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u2020_;
                           java.lang.StringBuilder recoveredValue26 = ((java.lang.StringBuilder)(recoveredValue25)).append((char)(recoveredValue6));
                           int recoveredValue27 = (int)(recoveredValue24);
                           recoveredValue1 = recoveredValue27;
                           continue looprecoveredValue2;
                        } else {
                           int recoveredValue28 = recoveredValue21 + (1);
                           java.lang.StringBuilder recoveredValue29 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u2020_;
                           java.lang.StringBuilder recoveredValue30 = ((java.lang.StringBuilder)(recoveredValue29)).append((char)((char)(93)));
                           int recoveredValue31 = (int)(recoveredValue28);
                           int recoveredValue32 = (int)(recoveredValue28);
                           recoveredValue21 = recoveredValue31;
                           recoveredValue22 = recoveredValue32;
                           continue looprecoveredValue23;
                        }
                     }
                  } else {
                     int recoveredValue33 = recoveredValue1;
                     int recoveredValue34 = (int)(recoveredValue33);
                     int recoveredValue35 = (int)(recoveredValue1);
                     looprecoveredValue36: while (true) {
                        if (recoveredValue35 <= 2) {
                           return;
                        } else {
                           int recoveredValue37 = recoveredValue34 + (-1);
                           java.lang.StringBuilder recoveredValue38 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u2020_;
                           java.lang.StringBuilder recoveredValue39 = ((java.lang.StringBuilder)(recoveredValue38)).append((char)((char)(93)));
                           int recoveredValue40 = (int)(recoveredValue37);
                           int recoveredValue41 = (int)(recoveredValue37);
                           recoveredValue34 = recoveredValue40;
                           recoveredValue35 = recoveredValue41;
                           continue looprecoveredValue36;
                        }
                     }
                  }
               }
            } else {
               int recoveredValue42 = recoveredValue1 + (1);
               int recoveredValue43 = (int)(recoveredValue42);
               recoveredValue1 = recoveredValue43;
               continue looprecoveredValue2;
            }
         } else {
            java.lang.RuntimeException recoveredValue44 = this.spr_u2592__u215B_();
            throw recoveredValue44;
         }
      }
   }

   private void spr_u254B__u215B_() {
      com.spire.presentation.packages.sprcmda recoveredValue0 = (com.spire.presentation.packages.sprcmda)(this);
      looprecoveredValue1: while (true) {
         int recoveredValue2 = this.spr_u2579__u2506_();
         boolean recoveredValue3 = recoveredValue0.spr_u2538__u215C_((int)(recoveredValue2));
         if ((recoveredValue3 ? 1 : 0) == 0) {
            int recoveredValue4 = this.spr_u2579__u2506_();
            if (recoveredValue4 == 60) {
               return;
            } else {
               int recoveredValue5 = this.spr_u2579__u2506_();
               if (recoveredValue5 < 0) {
                  return;
               } else {
                  ((com.spire.presentation.packages.sprcmda)(this)).spr_u00A9_ = ((0 & 1) != 0);
                  return;
               }
            }
         } else {
            java.lang.StringBuilder recoveredValue6 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u2020_;
            int recoveredValue7 = this.spr_u00A7_();
            char recoveredValue8 = (char)(recoveredValue7);
            java.lang.StringBuilder recoveredValue9 = ((java.lang.StringBuilder)(recoveredValue6)).append((char)(recoveredValue8));
            com.spire.presentation.packages.sprcmda recoveredValue10 = (com.spire.presentation.packages.sprcmda)(this);
            recoveredValue0 = recoveredValue10;
            continue looprecoveredValue1;
         }
      }
   }

   private void spr_u258B__u215C_(com.spire.presentation.packages.sprilda arg0) {
      ((com.spire.presentation.packages.sprcmda)(this)).spr_u3028__u215B_((boolean)(((1 & 1) != 0)));
      int recoveredValue0 = this.spr_u2579__u2506_();
      if (recoveredValue0 == 47) {
         return;
      } else {
         int recoveredValue1 = this.spr_u2579__u2506_();
         if (!(recoveredValue1 != 62)) {
            return;
         }
         java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u253F__u215B_();
         java.lang.String recoveredValue3 = recoveredValue2;
         ((com.spire.presentation.packages.sprcmda)(this)).spr_u222D__u215C_();
         ((com.spire.presentation.packages.sprcmda)(this)).spr_u2122__u215C_((int)(61));
         ((com.spire.presentation.packages.sprcmda)(this)).spr_u222D__u215C_();
         int recoveredValue4 = this.spr_u00A7_();
         switch (recoveredValue4) {
            case 34: {
            com.spire.presentation.packages.sprcmda recoveredValue5 = (com.spire.presentation.packages.sprcmda)(this);
            looprecoveredValue6: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprcmda recoveredValue7 = (com.spire.presentation.packages.sprcmda)(recoveredValue5);
                  recoveredValue5 = recoveredValue7;
                  continue looprecoveredValue6;
               } else {
                  java.lang.String recoveredValue8 = recoveredValue5.spr_u2505__u215C_((char)((char)(34)), (boolean)(((1 & 1) != 0)));
                  java.lang.String recoveredValue9 = recoveredValue8;
                  java.lang.String recoveredValue10 = "\tO\u001d\u0018\u0002R\u0010A\u0014";
                  java.lang.String recoveredValue11 = com.spire.presentation.packages.sprngk.spr_u2156__u201C_((java.lang.String)(recoveredValue10));
                  boolean recoveredValue12 = ((java.lang.String)(recoveredValue11)).equals((java.lang.Object)(recoveredValue3));
                  if ((recoveredValue12 ? 1 : 0) == 0) {
                     ((com.spire.presentation.packages.sprilda)(arg0)).spr_u2533__u2444_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue9));
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprcmda)(this)).spr_u2019_ = recoveredValue9;
                     ((com.spire.presentation.packages.sprilda)(arg0)).spr_u2533__u2444_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue9));
                     return;
                  }
               }
            }
            }
            case 39: {
            java.lang.String recoveredValue13 = this.spr_u2505__u215C_((char)((char)(39)), (boolean)(((1 & 1) != 0)));
            java.lang.String recoveredValue14 = recoveredValue13;
            java.lang.String recoveredValue15 = "\tO\u001d\u0018\u0002R\u0010A\u0014";
            java.lang.String recoveredValue16 = com.spire.presentation.packages.sprngk.spr_u2156__u201C_((java.lang.String)(recoveredValue15));
            boolean recoveredValue17 = ((java.lang.String)(recoveredValue16)).equals((java.lang.Object)(recoveredValue3));
            if ((recoveredValue17 ? 1 : 0) == 0) {
               ((com.spire.presentation.packages.sprilda)(arg0)).spr_u2533__u2444_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue14));
               return;
            } else {
               ((com.spire.presentation.packages.sprcmda)(this)).spr_u2019_ = recoveredValue14;
               ((com.spire.presentation.packages.sprilda)(arg0)).spr_u2533__u2444_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue14));
               return;
            }
            }
            default: {
            java.lang.String recoveredValue18 = "+7\u00148\u000e0\u0006y\u0003-\u0016+\u000b;\u0017-\u0007y\u00148\u000e,\u0007y\u000f8\u00102\u0017)L";
            java.lang.String recoveredValue19 = com.spire.presentation.packages.sprdwy.spr_u2156__u201C_((java.lang.String)(recoveredValue18));
            java.lang.RuntimeException recoveredValue20 = this.spr_u251A__u2019_((java.lang.String)(recoveredValue19));
            throw recoveredValue20;
            }
         }
      }
   }

   private void spr_u253A__u215B_() {
      ((com.spire.presentation.packages.sprcmda)(this)).spr_u00A9_ = ((0 & 1) != 0);
      com.spire.presentation.packages.sprcmda recoveredValue0 = (com.spire.presentation.packages.sprcmda)(this);
      looprecoveredValue1: while (true) {
         int recoveredValue2 = recoveredValue0.spr_u2579__u2506_();
         switch (recoveredValue2) {
            case -1: {
            return;
            }
            case 38: {
            int recoveredValue3 = this.spr_u00A7_();
            this.spr_u2023__u215C_();
            com.spire.presentation.packages.sprcmda recoveredValue4 = (com.spire.presentation.packages.sprcmda)(this);
            recoveredValue0 = recoveredValue4;
            continue looprecoveredValue1;
            }
            case 60: {
            return;
            }
            default: {
            java.lang.StringBuilder recoveredValue5 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u2020_;
            int recoveredValue6 = this.spr_u00A7_();
            char recoveredValue7 = (char)(recoveredValue6);
            java.lang.StringBuilder recoveredValue8 = ((java.lang.StringBuilder)(recoveredValue5)).append((char)(recoveredValue7));
            com.spire.presentation.packages.sprcmda recoveredValue9 = (com.spire.presentation.packages.sprcmda)(this);
            recoveredValue0 = recoveredValue9;
            continue looprecoveredValue1;
            }
         }
      }
   }

   private boolean spr_u2538__u215C_(int arg0) {
      switch (arg0) {
         case 9: case 10: case 13: case 32: {
         int recoveredValue0 = (int)(1);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               int recoveredValue2 = (int)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               return ((recoveredValue0 & 1) != 0);
            }
         }
         }
         default: {
         return ((0 & 1) != 0);
         }
      }
   }

   private void spr_u2023__u215C_() {
      int recoveredValue0 = this.spr_u2579__u2506_();
      if (!(recoveredValue0 != 35)) {
         int recoveredValue1 = this.spr_u00A7_();
         int recoveredValue2 = this.spr_u2519__u215B_();
         return;
      }
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u253F__u215B_();
      java.lang.String recoveredValue4 = recoveredValue3;
      ((com.spire.presentation.packages.sprcmda)(this)).spr_u2122__u215C_((int)(59));
      com.spire.presentation.packages.sprusca recoveredValue5 = com.spire.presentation.packages.sprcmda.spr_u2021_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprusca)(recoveredValue5)).spr_u2327__u2157_((java.lang.String)(recoveredValue4));
      switch (recoveredValue6) {
         case 0: {
         com.spire.presentation.packages.sprcmda recoveredValue7 = (com.spire.presentation.packages.sprcmda)(this);
         looprecoveredValue8: while (true) {
            if (!(0 != 0)) {
               java.lang.StringBuilder recoveredValue9 = ((com.spire.presentation.packages.sprcmda)(recoveredValue7)).spr_u2020_;
               java.lang.StringBuilder recoveredValue10 = ((java.lang.StringBuilder)(recoveredValue9)).append((char)((char)(38)));
               return;
            }
            com.spire.presentation.packages.sprcmda recoveredValue11 = (com.spire.presentation.packages.sprcmda)(recoveredValue7);
            recoveredValue7 = recoveredValue11;
            continue looprecoveredValue8;
         }
         }
         case 1: {
         java.lang.StringBuilder recoveredValue12 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u2020_;
         java.lang.StringBuilder recoveredValue13 = ((java.lang.StringBuilder)(recoveredValue12)).append((char)((char)(34)));
         return;
         }
         case 2: {
         java.lang.StringBuilder recoveredValue14 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u2020_;
         java.lang.StringBuilder recoveredValue15 = ((java.lang.StringBuilder)(recoveredValue14)).append((char)((char)(39)));
         return;
         }
         case 3: {
         java.lang.StringBuilder recoveredValue16 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u2020_;
         java.lang.StringBuilder recoveredValue17 = ((java.lang.StringBuilder)(recoveredValue16)).append((char)((char)(60)));
         return;
         }
         case 4: {
         java.lang.StringBuilder recoveredValue18 = ((com.spire.presentation.packages.sprcmda)(this)).spr_u2020_;
         java.lang.StringBuilder recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue18)).append((char)((char)(62)));
         return;
         }
         default: {
         java.lang.String recoveredValue20 = "\u001e\u00077\u0007+\u00035B7\r7O)\u0010<\u0006<\u00040\f<\u0006y\u00077\u00160\u0016 B+\u0007?\u0007+\u00077\u0001<B0\u0011y\f6\u0016y\u0011,\u0012)\r+\u0016<\u0006y\u000b7B-\n0\u0011y\u00128\u0010*\u0007+L";
         java.lang.String recoveredValue21 = com.spire.presentation.packages.sprdwy.spr_u2156__u201C_((java.lang.String)(recoveredValue20));
         java.lang.RuntimeException recoveredValue22 = this.spr_u251A__u2019_((java.lang.String)(recoveredValue21));
         throw recoveredValue22;
         }
      }
   }

   private int spr_u2519__u215B_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = this.spr_u2579__u2506_();
      if (recoveredValue1 != 120) {
         int recoveredValue2 = this.spr_u2579__u2506_();
         int recoveredValue3 = recoveredValue2;
         int recoveredValue4 = (int)(recoveredValue0);
         int recoveredValue5 = (int)(recoveredValue3);
         int recoveredValue6 = (int)(recoveredValue2);
         looprecoveredValue7: while (true) {
            if (recoveredValue6 < 0) {
               return (int)(recoveredValue4);
            } else {
               if (48 > recoveredValue5) {
                  return (int)(recoveredValue4);
               } else {
                  if (recoveredValue5 > 57) {
                     return (int)(recoveredValue4);
                  } else {
                     int recoveredValue8 = (4 + recoveredValue5);
                     int recoveredValue9 = (recoveredValue8 - 48);
                     int recoveredValue10 = (recoveredValue4 << recoveredValue9);
                     int recoveredValue11 = recoveredValue10;
                     int recoveredValue12 = this.spr_u00A7_();
                     int recoveredValue13 = this.spr_u2579__u2506_();
                     int recoveredValue14 = recoveredValue13;
                     int recoveredValue15 = (int)(recoveredValue11);
                     int recoveredValue16 = (int)(recoveredValue14);
                     int recoveredValue17 = (int)(recoveredValue14);
                     recoveredValue4 = recoveredValue15;
                     recoveredValue5 = recoveredValue16;
                     recoveredValue6 = recoveredValue17;
                     continue looprecoveredValue7;
                  }
               }
            }
         }
      } else {
         int recoveredValue18 = this.spr_u00A7_();
         int recoveredValue19 = this.spr_u2579__u2506_();
         int recoveredValue20 = recoveredValue19;
         int recoveredValue21 = (int)(recoveredValue0);
         int recoveredValue22 = (int)(recoveredValue20);
         int recoveredValue23 = (int)(recoveredValue20);
         looprecoveredValue24: while (true) {
            if (recoveredValue23 < 0) {
               return (int)(recoveredValue21);
            } else {
               if (48 > recoveredValue22) {
                  if (65 > recoveredValue22) {
                     if (97 > recoveredValue22) {
                        return (int)(recoveredValue21);
                     } else {
                        if (recoveredValue22 > 102) {
                           return (int)(recoveredValue21);
                        } else {
                           int recoveredValue25 = (4 + recoveredValue22);
                           int recoveredValue26 = (recoveredValue25 - 97);
                           int recoveredValue27 = (recoveredValue26 + 10);
                           int recoveredValue28 = (recoveredValue21 << recoveredValue27);
                           int recoveredValue29 = recoveredValue28;
                           int recoveredValue30 = this.spr_u00A7_();
                           int recoveredValue31 = this.spr_u2579__u2506_();
                           int recoveredValue32 = recoveredValue31;
                           int recoveredValue33 = (int)(recoveredValue29);
                           int recoveredValue34 = (int)(recoveredValue32);
                           int recoveredValue35 = (int)(recoveredValue32);
                           recoveredValue21 = recoveredValue33;
                           recoveredValue22 = recoveredValue34;
                           recoveredValue23 = recoveredValue35;
                           continue looprecoveredValue24;
                        }
                     }
                  } else {
                     if (recoveredValue22 > 70) {
                        if (97 > recoveredValue22) {
                           return (int)(recoveredValue21);
                        } else {
                           if (recoveredValue22 > 102) {
                              return (int)(recoveredValue21);
                           } else {
                              int recoveredValue36 = (4 + recoveredValue22);
                              int recoveredValue37 = (recoveredValue36 - 97);
                              int recoveredValue38 = (recoveredValue37 + 10);
                              int recoveredValue39 = (recoveredValue21 << recoveredValue38);
                              int recoveredValue40 = recoveredValue39;
                              int recoveredValue41 = this.spr_u00A7_();
                              int recoveredValue42 = this.spr_u2579__u2506_();
                              int recoveredValue43 = recoveredValue42;
                              int recoveredValue44 = (int)(recoveredValue40);
                              int recoveredValue45 = (int)(recoveredValue43);
                              int recoveredValue46 = (int)(recoveredValue43);
                              recoveredValue21 = recoveredValue44;
                              recoveredValue22 = recoveredValue45;
                              recoveredValue23 = recoveredValue46;
                              continue looprecoveredValue24;
                           }
                        }
                     } else {
                        int recoveredValue47 = (4 + recoveredValue22);
                        int recoveredValue48 = (recoveredValue47 - 65);
                        int recoveredValue49 = (recoveredValue48 + 10);
                        int recoveredValue50 = (recoveredValue21 << recoveredValue49);
                        int recoveredValue51 = recoveredValue50;
                        int recoveredValue52 = this.spr_u00A7_();
                        int recoveredValue53 = this.spr_u2579__u2506_();
                        int recoveredValue54 = recoveredValue53;
                        int recoveredValue55 = (int)(recoveredValue51);
                        int recoveredValue56 = (int)(recoveredValue54);
                        int recoveredValue57 = (int)(recoveredValue54);
                        recoveredValue21 = recoveredValue55;
                        recoveredValue22 = recoveredValue56;
                        recoveredValue23 = recoveredValue57;
                        continue looprecoveredValue24;
                     }
                  }
               } else {
                  if (recoveredValue22 > 57) {
                     if (65 > recoveredValue22) {
                        if (97 > recoveredValue22) {
                           return (int)(recoveredValue21);
                        } else {
                           if (recoveredValue22 > 102) {
                              return (int)(recoveredValue21);
                           } else {
                              int recoveredValue58 = (4 + recoveredValue22);
                              int recoveredValue59 = (recoveredValue58 - 97);
                              int recoveredValue60 = (recoveredValue59 + 10);
                              int recoveredValue61 = (recoveredValue21 << recoveredValue60);
                              int recoveredValue62 = recoveredValue61;
                              int recoveredValue63 = this.spr_u00A7_();
                              int recoveredValue64 = this.spr_u2579__u2506_();
                              int recoveredValue65 = recoveredValue64;
                              int recoveredValue66 = (int)(recoveredValue62);
                              int recoveredValue67 = (int)(recoveredValue65);
                              int recoveredValue68 = (int)(recoveredValue65);
                              recoveredValue21 = recoveredValue66;
                              recoveredValue22 = recoveredValue67;
                              recoveredValue23 = recoveredValue68;
                              continue looprecoveredValue24;
                           }
                        }
                     } else {
                        if (recoveredValue22 > 70) {
                           if (97 > recoveredValue22) {
                              return (int)(recoveredValue21);
                           } else {
                              if (recoveredValue22 > 102) {
                                 return (int)(recoveredValue21);
                              } else {
                                 int recoveredValue69 = (4 + recoveredValue22);
                                 int recoveredValue70 = (recoveredValue69 - 97);
                                 int recoveredValue71 = (recoveredValue70 + 10);
                                 int recoveredValue72 = (recoveredValue21 << recoveredValue71);
                                 int recoveredValue73 = recoveredValue72;
                                 int recoveredValue74 = this.spr_u00A7_();
                                 int recoveredValue75 = this.spr_u2579__u2506_();
                                 int recoveredValue76 = recoveredValue75;
                                 int recoveredValue77 = (int)(recoveredValue73);
                                 int recoveredValue78 = (int)(recoveredValue76);
                                 int recoveredValue79 = (int)(recoveredValue76);
                                 recoveredValue21 = recoveredValue77;
                                 recoveredValue22 = recoveredValue78;
                                 recoveredValue23 = recoveredValue79;
                                 continue looprecoveredValue24;
                              }
                           }
                        } else {
                           int recoveredValue80 = (4 + recoveredValue22);
                           int recoveredValue81 = (recoveredValue80 - 65);
                           int recoveredValue82 = (recoveredValue81 + 10);
                           int recoveredValue83 = (recoveredValue21 << recoveredValue82);
                           int recoveredValue84 = recoveredValue83;
                           int recoveredValue85 = this.spr_u00A7_();
                           int recoveredValue86 = this.spr_u2579__u2506_();
                           int recoveredValue87 = recoveredValue86;
                           int recoveredValue88 = (int)(recoveredValue84);
                           int recoveredValue89 = (int)(recoveredValue87);
                           int recoveredValue90 = (int)(recoveredValue87);
                           recoveredValue21 = recoveredValue88;
                           recoveredValue22 = recoveredValue89;
                           recoveredValue23 = recoveredValue90;
                           continue looprecoveredValue24;
                        }
                     }
                  } else {
                     int recoveredValue91 = (4 + recoveredValue22);
                     int recoveredValue92 = (recoveredValue91 - 48);
                     int recoveredValue93 = (recoveredValue21 << recoveredValue92);
                     int recoveredValue94 = recoveredValue93;
                     int recoveredValue95 = this.spr_u00A7_();
                     int recoveredValue96 = this.spr_u2579__u2506_();
                     int recoveredValue97 = recoveredValue96;
                     int recoveredValue98 = (int)(recoveredValue94);
                     int recoveredValue99 = (int)(recoveredValue97);
                     int recoveredValue100 = (int)(recoveredValue97);
                     recoveredValue21 = recoveredValue98;
                     recoveredValue22 = recoveredValue99;
                     recoveredValue23 = recoveredValue100;
                     continue looprecoveredValue24;
                  }
               }
            }
         }
      }
   }
}
