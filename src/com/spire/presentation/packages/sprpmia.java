package com.spire.presentation.packages;

public class sprpmia extends spreen {
   private byte[] spr_u2046_;
   private boolean spr_u2122_;
   private boolean spr_u2021_;
   private boolean spr_u2022_;
   private int spr_u00AE_;
   private byte[] spr_u00A9_;
   private sprzea spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private byte[] spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private spreen spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      throw new sprmmia(sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("g)@\u0000Q\"S8\\"));
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return false;
   }

   public void spr_u252B__u222D__uFEFF__u2014_/* $VF was: spr┫∭﻿— */() {
      if (this.spr_u2021_) {
         throw new sprmmia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dT OiQ,H!S-\u001c*]'R&Hi^,\u001c*]%P,XiH>U*Yg")));
      }

      if (this.spr_u2122_) {
         throw new sprmmia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fF5D8[\u001f@>Q-YlC-GlP%G<[?Q(\u001a")));
      }

      this.spr_u2021_ = true;
      byte[] abyte = this.spr_u2019_.spr_u222D__u2019_/* $VF was: spr∭’ */(this.spr_u2031_, 0, this.spr_u00B6_);
      if (this.spr_u203C_ != null && this.spr_u2020_ == 1) {
         this.spr_u203C_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
      }

      byte[] abyte1;
      if (this.spr_u203C_ instanceof sprpmia) {
         ((sprpmia)this.spr_u203C_).spr_u252B__u222D__uFEFF__u2014_/* $VF was: spr┫∭﻿— */();
         abyte1 = abyte;
      } else {
         this.spr_u203C_.spr_u222D__u00AE_/* $VF was: spr∭® */();
         abyte1 = abyte;
      }

      sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(abyte1, 0, abyte.length);
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(@sprbqa @sprkua byte[] abyte, int i, int j) {
      if (this.spr_u2020_ != 0) {
         throw new sprmmia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("R&HiU'\u001c\u001bY(XiQ&X,")));
      }

      if (i < 0) {
         throw new sprquha(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"Q+U8]:Q")), "offset");
      }

      if (j < 0) {
         throw new sprquha(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("R,[(H J,")), "count");
      }

      if (i > abyte.length - j) {
         throw new sprquha(
            new StringBuilder()
               .insert(0, sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("d[*R?Q8\u001f/[9Z8\u001dA>\u001cU>U!Q8Q>\u0014\"U!Qv\u0014"))
               .append(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("+I/Z,NiS?Y;Z%S>")))
               .toString()
         );
      }

      if (this.spr_u2031_ == null) {
         return 0;
      }

      int k = 0;
      if (j != 0 && (this.spr_u201D_ != this.spr_u201C_ || !this.spr_u2022_)) {
         if (this.spr_u2018_ == null) {
            byte[] abyte3 = new byte[this.spr_u2019_.spr_u2502_/* $VF was: spr│ */() << 2];
            boolean flag1 = true;
            this.spr_u00A9_ = abyte3;
            this.spr_u201D_ = 0;
            this.spr_u201C_ = 0;
            byte[] abyte2 = new byte[this.spr_u2019_.spr_u2507_/* $VF was: spr┇ */()];
            boolean flag = true;
            this.spr_u2018_ = abyte2;
            this.spr_u00AE_ = this.spr_u203C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u2018_, 0, this.spr_u2018_.length);
         }

         while (j > 0) {
            int l;
            if ((l = this.spr_u201C_ - this.spr_u201D_) < this.spr_u2019_.spr_u2507_/* $VF was: spr┇ */()) {
               int i1 = 0;
               this.spr_u2026_ = this.spr_u203C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u2031_, 0, this.spr_u2019_.spr_u2507_/* $VF was: spr┇ */());
               this.spr_u2022_ = this.spr_u2026_ < this.spr_u2019_.spr_u2507_/* $VF was: spr┇ */();
               int j1;
               if (!this.spr_u2022_) {
                  i1 = this.spr_u2019_.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u2018_, 0, this.spr_u2018_.length, this.spr_u00A9_, this.spr_u201C_);
                  j1 = l;
                  sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
                     sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_), 0, this.spr_u2026_
                  );
                  this.spr_u00AE_ = this.spr_u2026_;
               } else {
                  if (this.spr_u2026_ > 0) {
                     i1 = this.spr_u2019_.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u2018_, 0, this.spr_u2018_.length, this.spr_u00A9_, this.spr_u201C_);
                     sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
                        sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_), 0, this.spr_u2026_
                     );
                     this.spr_u00AE_ = this.spr_u2026_;
                     l += i1;
                     this.spr_u201C_ += i1;
                  }

                  if (!this.spr_u2021_) {
                     byte[] abyte1;
                     i1 = (abyte1 = this.spr_u2019_.spr_u222D__u2019_/* $VF was: spr∭’ */(this.spr_u2018_, 0, this.spr_u00AE_)).length;
                     sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
                        sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u00A9_), this.spr_u201C_, abyte1.length
                     );
                     sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(abyte1, 0, abyte1.length);
                     this.spr_u2021_ = true;
                  }

                  j1 = l;
               }

               l = j1 + i1;
               this.spr_u201C_ += i1;
            }

            if (this.spr_u201D_ > this.spr_u2019_.spr_u2502_/* $VF was: spr│ */()) {
               sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
                  sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u00A9_), this.spr_u201D_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u00A9_), 0, l
               );
               this.spr_u201C_ = this.spr_u201C_ - this.spr_u201D_;
               this.spr_u201D_ = 0;
            }

            l = j < l ? j : l;
            if (l > 0) {
               sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u00A9_), this.spr_u201D_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, l);
               this.spr_u201D_ += l;
               k += l;
               i += l;
               j -= l;
            }

            if (l != this.spr_u2019_.spr_u2507_/* $VF was: spr┇ */() && this.spr_u00AE_ != this.spr_u2019_.spr_u2507_/* $VF was: spr┇ */() || this.spr_u2022_) {
               j = 0;
            }
         }

         return k;
      } else {
         return k;
      }
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      throw new sprmmia("Position");
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      if (this.spr_u2020_ != 1) {
         throw new sprmmia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z#@l]\"\u0014\u001bF%@)\u0014![(Q")));
      }

      if (i < 0) {
         throw new sprquha(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("R,[(H J,")), "offset");
      }

      if (j < 0) {
         throw new sprquha(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"Q+U8]:Q")), "count");
      }

      if (i > abyte.length - j) {
         throw new sprquha(
            new StringBuilder()
               .insert(0, sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014&Z/O,Hb_&I'H`1Cl(N(Q,H,NiR(Q,\u0006i"))
               .append(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("V9R*Q>\u0014#B)F*X#C")))
               .toString()
         );
      }

      if (this.spr_u203C_ == null) {
         throw new sprkyja(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */(" R'Y;\u001c:H;Y(QiK(OiX O9S:Y-"));
      }

      int k = j;
      if (this.spr_u00B6_ > 0 && this.spr_u00B6_ != this.spr_u2019_.spr_u2507_/* $VF was: spr┇ */()) {
         int l = this.spr_u2019_.spr_u2507_/* $VF was: spr┇ */() - this.spr_u00B6_;
         l = j < l ? j : l;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), this.spr_u00B6_, l);
         this.spr_u00B6_ += l;
         i += l;
         j -= l;
      }

      int i2 = i;
      int l2 = j;

      while (l2 > 0) {
         if (this.spr_u00B6_ == this.spr_u2019_.spr_u2507_/* $VF was: spr┇ */()) {
            if (this.spr_u2046_ == null) {
               byte[] abyte2 = new byte[this.spr_u2019_.spr_u2502_/* $VF was: spr│ */()];
               boolean flag1 = true;
               this.spr_u2046_ = abyte2;
            }

            int i1 = this.spr_u2019_.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u2031_, 0, this.spr_u00B6_, this.spr_u2046_, 0);
            this.spr_u203C_.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_u2046_, 0, i1);
            this.spr_u00B6_ = 0;
         }

         if (this.spr_u2019_.spr_u25A4__u2018_/* $VF was: spr▤‘ */()) {
            int j2 = j & ~(this.spr_u2019_.spr_u2507_/* $VF was: spr┇ */() - 1);
            int j1 = j & this.spr_u2019_.spr_u2507_/* $VF was: spr┇ */() - 1;
            int k1 = (1 + j2 / this.spr_u2019_.spr_u2507_/* $VF was: spr┇ */()) * this.spr_u2019_.spr_u2502_/* $VF was: spr│ */();
            if (this.spr_u2031_.length < k1) {
               sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(this.spr_u2031_, 0, this.spr_u2031_.length);
               byte[] abyte1 = new byte[k1];
               boolean flag = true;
               this.spr_u2031_ = abyte1;
            }

            if (j2 > 0) {
               int l1 = this.spr_u2019_.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte, i, j2, this.spr_u2031_, 0);
               this.spr_u203C_.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_u2031_, 0, l1);
            }

            if (j1 > 0) {
               sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), k - j1, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, j1);
            }

            this.spr_u00B6_ = j1;
            l2 = j = 0;
         } else {
            int k2 = Math.min(this.spr_u2019_.spr_u2507_/* $VF was: spr┇ */() - this.spr_u00B6_, j);
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i2, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), this.spr_u00B6_, k2);
            i2 += k2;
            this.spr_u00B6_ += k2;
            l2 = j -= k2;
         }
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public sprpmia(spreen spreen, sprzea sprzea, int i) {
      if (i == 0) {
         if (!spreen.spr_u251D__u2502_/* $VF was: spr┝│ */()) {
            throw new sprquha(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fU\"\u00138\u0014>Q-Pl[\"\u0014?@>Q-Y")));
         }
      } else {
         if (i != 1) {
            throw new sprquha(sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("u>S9Y)Z8q4W)D8]#Z"), sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q&X,"));
         }

         if (!spreen.spr_u201D__u2502_/* $VF was: spr”│ */()) {
            throw new sprquha(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n]'\u001b=\u001c>N H,\u001c&RiO=N,]$")));
         }
      }

      this.spr_u203C_ = spreen;
      this.spr_u2019_ = sprzea;
      this.spr_u2020_ = i;
      this.spr_u2122_ = false;
      if (sprzea != null) {
         byte[] abyte = new byte[sprzea.spr_u2507_/* $VF was: spr┇ */()];
         boolean flag = true;
         this.spr_u2031_ = abyte;
      }
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return this.spr_u2020_ == 1;
   }

   @Override
   public void spr_u257A__u2502_(boolean arg0) {
      boolean recoveredValue0 = this.spr_u2122_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         return;
      } else {
         if ((arg0 ? 1 : 0) == 0) {
            this.spr_u2122_ = ((1 & 1) != 0);
            byte[] recoveredValue1 = this.spr_u2031_;
            if (recoveredValue1 == null) {
               byte[] recoveredValue2 = this.spr_u2046_;
               if (recoveredValue2 == null) {
                  if ((arg0 ? 1 : 0) == 0) {
                     return;
                  } else {
                     this.spr_u203C_ = null;
                     this.spr_u2031_ = null;
                     this.spr_u2046_ = null;
                     return;
                  }
               } else {
                  byte[] recoveredValue3 = this.spr_u2046_;
                  byte[] recoveredValue4 = this.spr_u2046_;
                  int recoveredValue5 = recoveredValue4.length;
                  com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue3), (int)(0), (int)(recoveredValue5));
                  if ((arg0 ? 1 : 0) == 0) {
                     return;
                  } else {
                     this.spr_u203C_ = null;
                     this.spr_u2031_ = null;
                     this.spr_u2046_ = null;
                     return;
                  }
               }
            } else {
               byte[] recoveredValue6 = this.spr_u2031_;
               byte[] recoveredValue7 = this.spr_u2031_;
               int recoveredValue8 = recoveredValue7.length;
               com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue6), (int)(0), (int)(recoveredValue8));
               byte[] recoveredValue9 = this.spr_u2046_;
               if (recoveredValue9 == null) {
                  if ((arg0 ? 1 : 0) == 0) {
                     return;
                  } else {
                     this.spr_u203C_ = null;
                     this.spr_u2031_ = null;
                     this.spr_u2046_ = null;
                     return;
                  }
               } else {
                  byte[] recoveredValue10 = this.spr_u2046_;
                  byte[] recoveredValue11 = this.spr_u2046_;
                  int recoveredValue12 = recoveredValue11.length;
                  com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue10), (int)(0), (int)(recoveredValue12));
                  if ((arg0 ? 1 : 0) == 0) {
                     return;
                  } else {
                     this.spr_u203C_ = null;
                     this.spr_u2031_ = null;
                     this.spr_u2046_ = null;
                     return;
                  }
               }
            }
         } else {
            boolean recoveredValue13 = this.spr_u2021_;
            if ((recoveredValue13 ? 1 : 0) != 0) {
               com.spire.presentation.packages.spreen recoveredValue14 = this.spr_u203C_;
               if (recoveredValue14 == null) {
                  this.spr_u2122_ = ((1 & 1) != 0);
                  byte[] recoveredValue15 = this.spr_u2031_;
                  if (recoveredValue15 == null) {
                     byte[] recoveredValue16 = this.spr_u2046_;
                     if (recoveredValue16 == null) {
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     } else {
                        byte[] recoveredValue17 = this.spr_u2046_;
                        byte[] recoveredValue18 = this.spr_u2046_;
                        int recoveredValue19 = recoveredValue18.length;
                        com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue17), (int)(0), (int)(recoveredValue19));
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     }
                  } else {
                     byte[] recoveredValue20 = this.spr_u2031_;
                     byte[] recoveredValue21 = this.spr_u2031_;
                     int recoveredValue22 = recoveredValue21.length;
                     com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue20), (int)(0), (int)(recoveredValue22));
                     byte[] recoveredValue23 = this.spr_u2046_;
                     if (recoveredValue23 == null) {
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     } else {
                        byte[] recoveredValue24 = this.spr_u2046_;
                        byte[] recoveredValue25 = this.spr_u2046_;
                        int recoveredValue26 = recoveredValue25.length;
                        com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue24), (int)(0), (int)(recoveredValue26));
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spreen recoveredValue27 = this.spr_u203C_;
                  ((com.spire.presentation.packages.spreen)(recoveredValue27)).spr_u222C__uFEFF__u2014_();
                  this.spr_u2122_ = ((1 & 1) != 0);
                  byte[] recoveredValue28 = this.spr_u2031_;
                  if (recoveredValue28 == null) {
                     byte[] recoveredValue29 = this.spr_u2046_;
                     if (recoveredValue29 == null) {
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     } else {
                        byte[] recoveredValue30 = this.spr_u2046_;
                        byte[] recoveredValue31 = this.spr_u2046_;
                        int recoveredValue32 = recoveredValue31.length;
                        com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue30), (int)(0), (int)(recoveredValue32));
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     }
                  } else {
                     byte[] recoveredValue33 = this.spr_u2031_;
                     byte[] recoveredValue34 = this.spr_u2031_;
                     int recoveredValue35 = recoveredValue34.length;
                     com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue33), (int)(0), (int)(recoveredValue35));
                     byte[] recoveredValue36 = this.spr_u2046_;
                     if (recoveredValue36 == null) {
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     } else {
                        byte[] recoveredValue37 = this.spr_u2046_;
                        byte[] recoveredValue38 = this.spr_u2046_;
                        int recoveredValue39 = recoveredValue38.length;
                        com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue37), (int)(0), (int)(recoveredValue39));
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     }
                  }
               }
            } else {
               ((com.spire.presentation.packages.sprpmia)(this)).spr_u252B__u222D__uFEFF__u2014_();
               com.spire.presentation.packages.spreen recoveredValue40 = this.spr_u203C_;
               if (recoveredValue40 == null) {
                  this.spr_u2122_ = ((1 & 1) != 0);
                  byte[] recoveredValue41 = this.spr_u2031_;
                  if (recoveredValue41 == null) {
                     byte[] recoveredValue42 = this.spr_u2046_;
                     if (recoveredValue42 == null) {
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     } else {
                        byte[] recoveredValue43 = this.spr_u2046_;
                        byte[] recoveredValue44 = this.spr_u2046_;
                        int recoveredValue45 = recoveredValue44.length;
                        com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue43), (int)(0), (int)(recoveredValue45));
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     }
                  } else {
                     byte[] recoveredValue46 = this.spr_u2031_;
                     byte[] recoveredValue47 = this.spr_u2031_;
                     int recoveredValue48 = recoveredValue47.length;
                     com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue46), (int)(0), (int)(recoveredValue48));
                     byte[] recoveredValue49 = this.spr_u2046_;
                     if (recoveredValue49 == null) {
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     } else {
                        byte[] recoveredValue50 = this.spr_u2046_;
                        byte[] recoveredValue51 = this.spr_u2046_;
                        int recoveredValue52 = recoveredValue51.length;
                        com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue50), (int)(0), (int)(recoveredValue52));
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spreen recoveredValue53 = this.spr_u203C_;
                  ((com.spire.presentation.packages.spreen)(recoveredValue53)).spr_u222C__uFEFF__u2014_();
                  this.spr_u2122_ = ((1 & 1) != 0);
                  byte[] recoveredValue54 = this.spr_u2031_;
                  if (recoveredValue54 == null) {
                     byte[] recoveredValue55 = this.spr_u2046_;
                     if (recoveredValue55 == null) {
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     } else {
                        byte[] recoveredValue56 = this.spr_u2046_;
                        byte[] recoveredValue57 = this.spr_u2046_;
                        int recoveredValue58 = recoveredValue57.length;
                        com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue56), (int)(0), (int)(recoveredValue58));
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     }
                  } else {
                     byte[] recoveredValue59 = this.spr_u2031_;
                     byte[] recoveredValue60 = this.spr_u2031_;
                     int recoveredValue61 = recoveredValue60.length;
                     com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue59), (int)(0), (int)(recoveredValue61));
                     byte[] recoveredValue62 = this.spr_u2046_;
                     if (recoveredValue62 == null) {
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     } else {
                        byte[] recoveredValue63 = this.spr_u2046_;
                        byte[] recoveredValue64 = this.spr_u2046_;
                        int recoveredValue65 = recoveredValue64.length;
                        com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue63), (int)(0), (int)(recoveredValue65));
                        if ((arg0 ? 1 : 0) == 0) {
                           return;
                        } else {
                           this.spr_u203C_ = null;
                           this.spr_u2031_ = null;
                           this.spr_u2046_ = null;
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      throw new sprmmia(sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fQ)_"));
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      throw new sprmmia("Position");
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      throw new sprmmia(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("p,R.H!"));
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return this.spr_u2020_ == 0;
   }
}
