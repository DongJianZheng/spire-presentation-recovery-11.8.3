package com.spire.presentation.packages;

public class sprgwga {
   private byte[] spr_u00B6_;
   private int spr_u201C_;
   private sprdqa spr_u2018_;
   private sprghha spr_u2020_;
   private int spr_u2026_;
   private sprlnga spr_u203C_;
   private boolean spr_u201D_;
   private boolean spr_u2031_;

   public sprdqa spr_u25A0__uFE3C__uFEFF__u2014_/* $VF was: spr■︼﻿— */() {
      return this.spr_u2018_;
   }

   public int spr_u2522__u203C__uFEFF__u2014_/* $VF was: spr┢‼﻿— */(byte[] abyte, int i, int j) {
      this.spr_u250D__uFE3C__uFEFF__u2014_/* $VF was: spr┍︼﻿— */(false, 2);
      return this.spr_u25A8__u2031__uFEFF__u2014_/* $VF was: spr▨‱﻿— */(abyte, i, j);
   }

   public void spr_u2527__uFE3B__uFEFF__u2014_/* $VF was: spr┧︻﻿— */(sprdqa sprdqa) {
      this.spr_u2018_ = sprdqa;
   }

   public sprgwga(sprlnga sprlnga) {
      byte[] abyte = new byte[3];
      boolean flag = true;
      this.spr_u00B6_ = abyte;
      this.spr_u203C_ = sprlnga;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public int spr_u25A8__u2031__uFEFF__u2014_/* $VF was: spr▨‱﻿— */(byte[] abyte, int i, int j) {
      if (i < 0) {
         throw spr_u222B__uFE3C__uFEFF__u2014_/* $VF was: spr∫︼﻿— */(
            "offset",
            i,
            sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "M\u0017d\u0002g\u0005\"\u001cw\u0002vQ`\u0014\"\u001fm\u001f/\u001fg\u0016c\u0005k\u0007gQk\u001fv\u0014e\u0014p_"
            )
         );
      }

      if (j < 0) {
         throw spr_u222B__uFE3C__uFEFF__u2014_/* $VF was: spr∫︼﻿— */("length", j, sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("DNfL|C(F}X|\u000bjN(EgE%EmLi_a]m\u000baE|NoNz\u0005"));
      }

      if (abyte.length < i + j) {
         throw new sprawja(
            sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0013w\u0017d\u0014pQn\u0014l\u0016v\u0019\"\u0018qQq\u001cc\u001dn\u0014pQv\u0019c\u001f\"\u0005j\u0014\"\u0002w\u001c\"\u001edQm\u0017d\u0002g\u0005\"\u0010l\u0015\"\u001dg\u001fe\u0005j_"
            )
         );
      }

      if (this.spr_u203C_.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         return 0;
      }

      if (j == 0) {
         return 0;
      }

      int k = i;
      int l = i + j;
      int i1;
      if (this.spr_u201C_ >= 0) {
         for (int k3 = i1 = this.spr_u201C_; k3 < 3; k3 = ++i1) {
            abyte[k++] = this.spr_u00B6_[this.spr_u201C_++];
            if (k == l) {
               return l - i;
            }
         }
      }

      for (int i2 = i1 = 0; i2 < 3; i2 = i1) {
         this.spr_u00B6_[i1++] = 0;
      }

      this.spr_u201C_ = -1;
      int j1;
      if ((j1 = (i1 = (int)Math.ceil(1.3333333333333333 * j)) % 4) > 0) {
         i1 += 4 - j1;
      }

      char[] achar1 = new char[i1];
      byte b4 = 1;
      char[] achar = achar1;
      int k1 = this.spr_u2018_ != null ? this.spr_u2018_.spr_u2592__u2018_/* $VF was: spr▒‘ */(achar, 0, i1) : this.spr_u25A5__u203C__uFEFF__u2014_/* $VF was: spr▥‼﻿— */(achar, 0, i1);
      byte b0 = 0;
      byte b1 = 0;
      int l1;
      int j2 = l1 = 0;

      while (true) {
         if (j2 >= k1 - 3) {
            /* original bytecode retains l directly */
            break;
         }

         if ((l1 = this.spr_u25CF__uFE3B__uFEFF__u2014_/* $VF was: spr●︻﻿— */(achar, k1, l1)) == k1) {
            /* original bytecode retains l directly */
            break;
         }

         b0 = (byte)((this.spr_u2523__uFE3C__uFEFF__u2014_/* $VF was: spr┣︼﻿— */(achar[l1]) & 255) << 2);
         if (k < l) {
            abyte[k] = b0;
         } else if (b0 != 0) {
            if (this.spr_u201C_ < 0) {
               this.spr_u201C_ = 0;
            }

            this.spr_u00B6_[0] = b0;
         }

         if (++l1 == k1) {
            /* original bytecode retains l directly */
            break;
         }

         if ((l1 = this.spr_u25CF__uFE3B__uFEFF__u2014_/* $VF was: spr●︻﻿— */(achar, k1, l1)) == k1) {
            /* original bytecode retains l directly */
            break;
         }

         b1 = (byte)(((b0 = this.spr_u2523__uFE3C__uFEFF__u2014_/* $VF was: spr┣︼﻿— */(achar[l1])) & 255) >> 4);
         byte b2;
         if (k < l) {
            int l2 = k;
            b4 = (byte)((abyte[k] & 255) + (b1 & 255));
            k++;
            abyte[l2] = b4;
            b2 = b0;
         } else {
            if (b1 != 0) {
               if (this.spr_u201C_ < 0) {
                  this.spr_u201C_ = 0;
               }

               this.spr_u00B6_[0] = (byte)((this.spr_u00B6_[0] & 255) + (b1 & 255));
            }

            b2 = b0;
         }

         b1 = (byte)((b2 & 255 & 15) << 4);
         if (k < l) {
            abyte[k] = b1;
         } else if (b1 != 0) {
            if (this.spr_u201C_ < 0) {
               this.spr_u201C_ = 1;
            }

            this.spr_u00B6_[1] = b1;
         }

         if (++l1 == k1) {
            /* original bytecode retains l directly */
            break;
         }

         if ((l1 = this.spr_u25CF__uFE3B__uFEFF__u2014_/* $VF was: spr●︻﻿— */(achar, k1, l1)) == k1) {
            /* original bytecode retains l directly */
            break;
         }

         b1 = (byte)(((b0 = this.spr_u2523__uFE3C__uFEFF__u2014_/* $VF was: spr┣︼﻿— */(achar[l1])) & 255) >> 2);
         byte b3;
         if (k < l) {
            int i3 = k;
            b4 = (byte)((abyte[k] & 255) + (b1 & 255));
            k++;
            abyte[i3] = b4;
            b3 = b0;
         } else {
            if (b1 != 0) {
               if (this.spr_u201C_ < 0) {
                  this.spr_u201C_ = 1;
               }

               this.spr_u00B6_[1] = (byte)((this.spr_u00B6_[1] & 255) + (b1 & 255));
            }

            b3 = b0;
         }

         b1 = (byte)((b3 & 255 & 3) << 6);
         if (k < l) {
            abyte[k] = b1;
         } else if (b1 != 0) {
            if (this.spr_u201C_ < 0) {
               this.spr_u201C_ = 2;
            }

            this.spr_u00B6_[2] = b1;
         }

         if (++l1 == k1) {
            /* original bytecode retains l directly */
            break;
         }

         if ((l1 = this.spr_u25CF__uFE3B__uFEFF__u2014_/* $VF was: spr●︻﻿— */(achar, k1, l1)) == k1) {
            /* original bytecode retains l directly */
            break;
         }

         b1 = this.spr_u2523__uFE3C__uFEFF__u2014_/* $VF was: spr┣︼﻿— */(achar[l1]);
         if (k < l) {
            int j3 = k;
            b4 = (byte)((abyte[k] & 255) + (b1 & 255));
            k++;
            abyte[j3] = b4;
         } else if (b1 != 0) {
            if (this.spr_u201C_ < 0) {
               this.spr_u201C_ = 2;
            }

            this.spr_u00B6_[2] = (byte)((this.spr_u00B6_[2] & 255) + (b1 & 255));
         }

         j2 = ++l1;
      }

      return (l1 = Math.min(l - i, k - i)) < j && k1 > 0 ? l1 + this.spr_u25A8__u2031__uFEFF__u2014_/* $VF was: spr▨‱﻿— */(abyte, i + l1, j - l1) : l1;
   }

   public int spr_u2103__u2030__uFEFF__u2014_/* $VF was: spr℃‰﻿— */(byte[] abyte, int i, int j) {
      this.spr_u250D__uFE3C__uFEFF__u2014_/* $VF was: spr┍︼﻿— */(false, 4);
      return this.spr_u2103__u2031__uFEFF__u2014_/* $VF was: spr℃‱﻿— */(abyte, i, j);
   }

   public int spr_u25A5__u203C__uFEFF__u2014_/* $VF was: spr▥‼﻿— */(char[] achar, int i, int j) {
      int k = this.spr_u2026_;
      if (this.spr_u2026_ == 0) {
         this.spr_u250D__uFE3C__uFEFF__u2014_/* $VF was: spr┍︼﻿— */(false, 0);
      }

      if (i < 0) {
         throw spr_u222B__uFE3C__uFEFF__u2014_/* $VF was: spr∫︼﻿— */("offset", i, sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("GMnXm_(F}X|\u000bjN(EgE%EmLi_a]m\u000baE|NoNz\u0005"));
      }

      if (j < 0) {
         throw spr_u222B__uFE3C__uFEFF__u2014_/* $VF was: spr∫︼﻿— */(
            "length",
            j,
            sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "N\u0014l\u0016v\u0019\"\u001cw\u0002vQ`\u0014\"\u001fm\u001f/\u001fg\u0016c\u0005k\u0007gQk\u001fv\u0014e\u0014p_"
            )
         );
      }

      if (achar.length < i + j) {
         throw new sprawja(sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("I}MnNz\u000bdNfL|C(B{\u000b{FiGdNz\u000b|CiE(_`N(X}F(Dn\u000bgMnXm_(JfO(GmEo_`\u0005"));
      }

      if (j == 0) {
         return 0;
      }

      if (!this.spr_u201D_ && this.spr_u203C_.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         return 0;
      }

      boolean flag;
      boolean flag1 = flag = true;

      while (flag1 && this.spr_u2020_.spr_u2031__u2013_/* $VF was: spr‱– */() < j) {
         switch (this.spr_u203C_.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
            case 3:
            case 4:
            case 13:
            case 14:

               label73: {
                  if (this.spr_u201D_) {
                     switch (this.spr_u203C_.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
                        case 2:
                        case 3:
                        case 4:
                        case 13:
                        case 14:
                           this.spr_u00A7_/* $VF was: spr§ */();
                           break label73;
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        default:
                           flag = false;
                     }
                  }

               }

               this.spr_u2020_.spr_u253F__u2523_/* $VF was: spr┿┣ */(this.spr_u203C_.spr_u2540_/* $VF was: spr╀ */());
               this.spr_u201D_ = true;
               flag1 = flag;
               break;
            default:
               flag1 = flag = false;
         }
      }

      this.spr_u2026_ = k;
      int l;
      if ((l = this.spr_u2020_.spr_u2031__u2013_/* $VF was: spr‱– */()) > j) {
         l = j;
      }

      String s = this.spr_u2020_.spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(0, l);
      this.spr_u2020_.spr_u2532__u21C7__uFEFF__u2014_/* $VF was: spr┲⇇﻿— */(0, s.length());
      sprraia.spr_u2013__u222B__uFEFF__u2014_/* $VF was: spr–∫﻿— */(s, 0, achar, i, s.length());
      return l < j && flag ? l + this.spr_u25A5__u203C__uFEFF__u2014_/* $VF was: spr▥‼﻿— */(achar, i + l, j - l) : l;
   }

   public int spr_u25A8__u2030__uFEFF__u2014_/* $VF was: spr▨‰﻿— */(byte[] abyte, int i, int j) {
      this.spr_u250D__uFE3C__uFEFF__u2014_/* $VF was: spr┍︼﻿— */(true, 3);
      return this.spr_u2103__u2031__uFEFF__u2014_/* $VF was: spr℃‱﻿— */(abyte, i, j);
   }

   public int spr_u232C__u203C__uFEFF__u2014_/* $VF was: spr⌬‼﻿— */(byte[] abyte, int i, int j) {
      this.spr_u250D__uFE3C__uFEFF__u2014_/* $VF was: spr┍︼﻿— */(true, 1);
      return this.spr_u25A8__u2031__uFEFF__u2014_/* $VF was: spr▨‱﻿— */(abyte, i, j);
   }

   public static sprcqq spr_u222B__uFE3C__uFEFF__u2014_/* $VF was: spr∫︼﻿— */(String s, Object object, String s1) {
      return new sprawja(s, object, s1);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      if (!this.spr_u2031_) {
         this.spr_u2031_ = true;
         if (this.spr_u201D_) {
            switch (this.spr_u203C_.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
               case 3:
               case 4:
               case 13:
               case 14:

                  this.spr_u203C_.spr_u00A7_/* $VF was: spr§ */();
               default:
                  switch (this.spr_u2026_) {
                     case 1:
                     case 3:

                        this.spr_u203C_.spr_u00A7_/* $VF was: spr§ */();
                  }
            }
         }

         this.spr_u201C_ = -1;
         this.spr_u2026_ = 0;
         this.spr_u201D_ = false;
         this.spr_u2031_ = false;
      }
   }

   public int spr_u2103__u2031__uFEFF__u2014_/* $VF was: spr℃‱﻿— */(byte[] abyte, int i, int j) {
      if (i < 0) {
         throw spr_u222B__uFE3C__uFEFF__u2014_/* $VF was: spr∫︼﻿— */("offset", i, sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("GMnXm_(F}X|\u000bjN(EgE%EmLi_a]m\u000baE|NoNz\u0005"));
      }

      if (j < 0) {
         throw spr_u222B__uFE3C__uFEFF__u2014_/* $VF was: spr∫︼﻿— */(
            "length",
            j,
            sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "N\u0014l\u0016v\u0019\"\u001cw\u0002vQ`\u0014\"\u001fm\u001f/\u001fg\u0016c\u0005k\u0007gQk\u001fv\u0014e\u0014p_"
            )
         );
      }

      if (abyte.length < i + j) {
         throw new sprawja(sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("I}MnNz\u000bdNfL|C(B{\u000b{FiGdNz\u000b|CiE(_`N(X}F(Dn\u000bgMnXm_(JfO(GmEo_`\u0005"));
      }

      if (j == 0) {
         return 0;
      }

      char[] achar1 = new char[j * 2];
      boolean flag = true;
      char[] achar = achar1;
      int k = this.spr_u2018_ != null ? this.spr_u2018_.spr_u2592__u2018_/* $VF was: spr▒‘ */(achar, 0, j * 2) : this.spr_u25A5__u203C__uFEFF__u2014_/* $VF was: spr▥‼﻿— */(achar, 0, j * 2);
      return spruwga.spr_u2525__u06E9__uFEFF__u2014_/* $VF was: spr┥۩﻿— */(achar, i, k, abyte);
   }

   private void spr_u250D__uFE3C__uFEFF__u2014_(boolean arg0, int arg1) {
      if (this.spr_u2026_ == 0) {
         int var10000;
         if (this.spr_u2020_ == null) {
            var10000 = arg1;
            this.spr_u2020_ = new sprghha();
         } else {
            this.spr_u2020_.spr_u215B__u2505_(0);
            var10000 = arg1;
         }

         if (var10000 != 0) {
            if (this.spr_u203C_.spr_u2505__u203C__uFEFF__u2014_() == 1) {
               switch (this.spr_u203C_.spr_u2586__u2122_()) {
                  case 1:

                     if (arg0) {
                        if (!this.spr_u203C_.spr_u2589__u2542_()) {
                           this.spr_u203C_.spr_u00A7_();
                        }

                        this.spr_u2026_ = arg1;
                        return;
                     }
                     break;
                  case 2:
                  case 3:
                  case 4:
                  case 13:
                  case 14:
                     if (!arg0) {
                        this.spr_u2026_ = arg1;
                        return;
                     }
                  case 5:
                  case 6:
                  case 7:
                  case 8:
                  case 9:
                  case 10:
                  case 11:
                  case 12:
               }

               throw new spryyga(arg0 ? sprdtd.spr_u2156__u201C_("ymJlNz\u000baX(Eg_([gXa_aDfNl\u000bgE(Jf\u000bmGmFmE|\u0005") : sprwys.spr_u2156__u201C_("P\u0014c\u0015g\u0003\"\u0018qQl\u001evQr\u001eq\u0018v\u0018m\u001fg\u0015\"\u001elQcQv\u0014z\u0005\"\u001fm\u0015g_"));
            }
         }
      } else if (this.spr_u2026_ != arg1) {
         throw this.spr_u2550__uFE3C__uFEFF__u2014_(arg1);
      }
   }

   private int spr_u25CF__uFE3B__uFEFF__u2014_(char[] arg0, int arg1, int arg2) {
      while(arg0[arg2] == '=' || sprazga.spr_u2538__u215C_(arg0[arg2])) {
         ++arg2;
         if (arg1 == arg2) {
            return arg2;
         }
      }

      return arg2;
   }

   private byte spr_u2523__uFE3C__uFEFF__u2014_(char arg0) {
      switch (arg0) {
         case 43:

            return 62;
         case 47:
            return 63;
         default:
            if (arg0 >= 65 && arg0 <= 90) {
               return (byte)(arg0 - 65);
            } else if (arg0 >= 97 && arg0 <= 122) {
               return (byte)(arg0 - 97 + 26);
            } else if (arg0 >= 48 && arg0 <= 57) {
               return (byte)(arg0 - 48 + 52);
            } else {
               throw new spryyga(sprwys.spr_u2156__u201C_("8l\u0007c\u001dk\u0015\"3c\u0002gG6Qa\u0019c\u0003c\u0012v\u0014pQu\u0010qQd\u001ew\u001ff_"));
            }
      }
   }

   private boolean spr_u00A7_() {
      this.spr_u2031_ = true;
      boolean flag = this.spr_u203C_.spr_u00A7_();
      this.spr_u2031_ = false;
      return flag;
   }

   private spreica spr_u2550__uFE3C__uFEFF__u2014_(int arg0) {
      return new spreica(sprraia.spr_u215C__u2031__uFEFF__u2014_(
         sprwys.spr_u2156__u201C_("8l\007c\035k\025\"\020v\005g\034r\005\"\005mQp\024c\025\"\023k\037c\003{Qa\036l\005g\037vQ`\010\"\0122\014.Qu\031k\035gQm\037a\024\"\023k\037c\003{Qp\024c\025k\037eQu\020qQq\005c\003v\024fQ`\010\"\0123\014"),
         Integer.valueOf(arg0),
         Integer.valueOf(this.spr_u2026_)
      ));
   }

}
