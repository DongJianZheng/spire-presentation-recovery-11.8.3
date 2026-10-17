package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprkvda extends sprrtda {
   private boolean spr_u2046_;
   private BigInteger spr_u2122_;
   private BigInteger spr_u2021_;
   private sprktda spr_u2022_;
   private BigInteger spr_u00AE_;
   private boolean spr_u00A9_;
   private static final int spr_u2019_ = 1024;
   private BigInteger spr_u00B6_;
   private BigInteger spr_u201C_;
   private BigInteger spr_u2018_;
   private boolean spr_u2020_;
   private BigInteger spr_u2026_;
   private boolean spr_u203C_ ;
   public final sprlyq<sprktda> spr_u201D_;
   private BigInteger spr_u2031_;

   

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u2046_) {
         if (this.spr_u2018_ != null) {
            this.spr_u2018_ = BigInteger.ZERO;
            this.spr_u2018_ = null;
         }

         if (this.spr_u00AE_ != null) {
            this.spr_u00AE_ = BigInteger.ZERO;
            this.spr_u00AE_ = null;
         }

         if (this.spr_u2122_ != null) {
            this.spr_u2122_ = BigInteger.ZERO;
            this.spr_u2122_ = null;
         }

         if (this.spr_u201C_ != null) {
            this.spr_u201C_ = BigInteger.ZERO;
            this.spr_u201C_ = null;
         }

         if (this.spr_u2021_ != null) {
            this.spr_u2021_ = BigInteger.ZERO;
            this.spr_u2021_ = null;
         }

         if (this.spr_u2031_ != null) {
            this.spr_u2031_ = BigInteger.ZERO;
            this.spr_u2031_ = null;
         }

         if (i) {
            if (this.spr_u00B6_ != null) {
               this.spr_u00B6_ = BigInteger.ZERO;
               this.spr_u00B6_ = null;
            }

            if (this.spr_u2026_ != null) {
               this.spr_u2026_ = BigInteger.ZERO;
               this.spr_u2026_ = null;
            }
         }
      }

      this.spr_u2046_ = true;
   }

   @Override
   public int spr_u251B__u2022_/* $VF was: spr┛• */() {
      if (this.spr_u2020_) {
         int i;
         if (((i = this.spr_u2026_.bitLength()) & 7) != 0) {
            i += 8 - (i & 7);
         }

         return i;
      } else {
         return super.spr_u251B__u2022_/* $VF was: spr┛• */();
      }
   }

   public boolean spr_u222E__u215E_/* $VF was: spr∮⅞ */() {
      return !this.spr_u2020_ || this.spr_u203C_;
   }

   @Override
   public void spr_u2158__u215E_/* $VF was: spr⅘⅞ */(sprftha sprftha) {
      if (this.spr_u2046_) {
         throw new sprofia(
            sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("#_\u0011J\tS\u001a\u001a\u001f[\u001b\u001a\fS\u001bJ\u0007I\r^"))
         );
      }

      if (sprftha.spr_u00B6_ == null) {
         throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("zsDi^tP:rbGuY\u007fYn")));
      }

      if (sprftha.spr_u201C_ == null) {
         throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0001I\u001bS\u0006]Hw\u0007^\u001dV\u001dI")));
      }

      this.spr_u00B6_ = sprsaea.spr_u2512__u215F_/* $VF was: spr┒⅟ */(sprftha.spr_u00B6_);
      this.spr_u2026_ = sprsaea.spr_u2512__u215F_/* $VF was: spr┒⅟ */(sprftha.spr_u201C_);
      if (sprftha.spr_u2031_ != null) {
         this.spr_u2018_ = sprsaea.spr_u2512__u215F_/* $VF was: spr┒⅟ */(sprftha.spr_u2031_);
      }

      if (sprftha.spr_u2026_ != null) {
         this.spr_u201C_ = sprsaea.spr_u2512__u215F_/* $VF was: spr┒⅟ */(sprftha.spr_u2026_);
      }

      if (sprftha.spr_u203C_ != null) {
         this.spr_u2021_ = sprsaea.spr_u2512__u215F_/* $VF was: spr┒⅟ */(sprftha.spr_u203C_);
      }

      if (sprftha.spr_u201D_ != null) {
         this.spr_u2031_ = sprsaea.spr_u2512__u215F_/* $VF was: spr┒⅟ */(sprftha.spr_u201D_);
      }

      if (sprftha.spr_u2018_ != null) {
         this.spr_u00AE_ = sprsaea.spr_u2512__u215F_/* $VF was: spr┒⅟ */(sprftha.spr_u2018_);
      }

      if (sprftha.spr_u2020_ != null) {
         this.spr_u2122_ = sprsaea.spr_u2512__u215F_/* $VF was: spr┒⅟ */(sprftha.spr_u2020_);
      }

      this.spr_u2020_ = true;
      boolean flag = this.spr_u00AE_ != null && this.spr_u2122_ != null && this.spr_u201C_ != null;
      this.spr_u203C_ = flag && this.spr_u2021_ != null && this.spr_u2031_ != null;
      if (flag) {
         boolean flag1;
         if (flag1 = sprsaea.spr_u21C6__u215E_/* $VF was: spr⇆⅞ */(this.spr_u2026_, sprsaea.spr_u322B__u20E1__u215E_/* $VF was: spr㈫⃡⅞ */(this.spr_u00AE_, this.spr_u2122_))) {
            BigInteger biginteger = sprsaea.spr_u25A7__u215E_/* $VF was: spr▧⅞ */(this.spr_u00AE_, sprsaea.spr_u2440__u215F_/* $VF was: spr⑀⅟ */(1L));
            BigInteger biginteger1 = sprsaea.spr_u25A7__u215E_/* $VF was: spr▧⅞ */(this.spr_u2122_, sprsaea.spr_u2440__u215F_/* $VF was: spr⑀⅟ */(1L));
            BigInteger biginteger2 = sprsaea.spr_u322B__u20E1__u215E_/* $VF was: spr㈫⃡⅞ */(biginteger, biginteger1);
            BigInteger biginteger3 = this.spr_u00B6_.modInverse(biginteger2);
            if (!(flag1 = sprsaea.spr_u21C6__u215E_/* $VF was: spr⇆⅞ */(this.spr_u2018_, biginteger3)) && this.spr_u203C_) {
               flag1 = sprsaea.spr_u21C6__u215E_/* $VF was: spr⇆⅞ */(this.spr_u201C_, sprsaea.spr_u2553__u215E_/* $VF was: spr╓⅞ */(biginteger3, biginteger))
                  && sprsaea.spr_u21C6__u215E_/* $VF was: spr⇆⅞ */(this.spr_u2021_, sprsaea.spr_u2553__u215E_/* $VF was: spr╓⅞ */(biginteger3, biginteger1))
                  && sprsaea.spr_u21C6__u215E_/* $VF was: spr⇆⅞ */(this.spr_u2031_, this.spr_u2122_.modInverse(this.spr_u00AE_));
            }
         }

         if (!flag1) {
            throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("JEsA{C\u007f\u0018jBx[sT:\\\u007fN:ZsDwVnTr")));
         }
      }
   }

   @Override
   public sprftha spr_u2593__u215E_/* $VF was: spr▓⅞ */(boolean i) {
      if (this.spr_u2046_) {
         throw new sprofia(
            sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("#_\u0011J\tS\u001a\u001a\u001f[\u001b\u001a\fS\u001bJ\u0007I\r^"))
         );
      }

      if (!this.spr_u2020_) {
         this.spr_u2503_/* $VF was: spr┃ */();
      }

      sprftha sprftha = new sprftha();
      sprftha.spr_u00B6_ = sprsaea.spr_u2506__u215F_/* $VF was: spr┆⅟ */(this.spr_u00B6_);
      sprftha.spr_u201C_ = sprsaea.spr_u2506__u215F_/* $VF was: spr┆⅟ */(this.spr_u2026_);
      if (i) {
         if (this.spr_u2018_ == null) {
            throw new sprlcia(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("W^iDsY}\u0017jEsA{C\u007f\u0017qRc"));
         }

         sprftha.spr_u2031_ = sprsaea.spr_u2506__u215F_/* $VF was: spr┆⅟ */(this.spr_u2018_);
         if (sprftha.spr_u2031_.length != sprftha.spr_u201C_.length) {
            byte[] abyte1 = new byte[sprftha.spr_u201C_.length];
            boolean flag = true;
            byte[] abyte = abyte1;
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprftha.spr_u2031_),
               0,
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte),
               abyte.length - sprftha.spr_u2031_.length,
               sprftha.spr_u2031_.length
            );
            sprftha.spr_u2031_ = abyte;
         }

         if (this.spr_u00AE_ != null && this.spr_u2122_ != null && this.spr_u201C_ != null && this.spr_u2021_ != null && this.spr_u2031_ != null) {
            int j = this.spr_u251B__u2022_/* $VF was: spr┛• */() >> 4;
            sprftha.spr_u2018_ = this.spr_u2247__u215E_/* $VF was: spr≇⅞ */(this.spr_u00AE_, j);
            sprftha.spr_u2020_ = this.spr_u2247__u215E_/* $VF was: spr≇⅞ */(this.spr_u2122_, j);
            sprftha.spr_u2026_ = this.spr_u2247__u215E_/* $VF was: spr≇⅞ */(this.spr_u201C_, j);
            sprftha.spr_u203C_ = this.spr_u2247__u215E_/* $VF was: spr≇⅞ */(this.spr_u2021_, j);
            sprftha.spr_u201D_ = this.spr_u2247__u215E_/* $VF was: spr≇⅞ */(this.spr_u2031_, j);
         }
      }

      return sprftha;
   }

   

   public boolean spr_u222F__u215F_/* $VF was: spr∯⅟ */() {
      return this.spr_u2020_ && (this.spr_u2018_ == null || this.spr_u2026_ == null);
   }

   @Override
   public String spr_u2518__u203B_/* $VF was: spr┘※ */() {
      return "http://www.w3.org/2000/09/xmldsig#rsa-sha1";
   }

   @Override
   public byte[] spr_u2509__u215E_/* $VF was: spr┉⅞ */(byte[] abyte) {
      if (this.spr_u2046_) {
         throw new sprofia(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018O\nV\u0001YHQ\rC"));
      }

      if (!this.spr_u2020_) {
         this.spr_u2503_/* $VF was: spr┃ */();
      }

      byte[] abyte1 = this.spr_u2247__u215E_/* $VF was: spr≇⅞ */(
         sprsaea.spr_u2512__u215F_/* $VF was: spr┒⅟ */(abyte).modPow(this.spr_u00B6_, this.spr_u2026_), this.spr_u251B__u2022_/* $VF was: spr┛• */() >> 3
      );
      BigInteger biginteger = BigInteger.ZERO;
      BigInteger biginteger1 = BigInteger.ZERO;
      return abyte1;
   }

   @Override
   public byte[] spr_u233C__u215E_/* $VF was: spr⌼⅞ */(byte[] abyte) {
      if (this.spr_u2046_) {
         throw new sprofia(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("jEsA{C\u007f\u0017qRc"));
      }

      if (!this.spr_u2020_) {
         this.spr_u2503_/* $VF was: spr┃ */();
      }

      BigInteger biginteger = sprsaea.spr_u2512__u215F_/* $VF was: spr┒⅟ */(abyte);
      BigInteger biginteger1 = null;
      if (this.spr_u00A9_) {
         biginteger = sprsaea.spr_u2553__u215E_/* $VF was: spr╓⅞ */(
            sprsaea.spr_u322B__u20E1__u215E_/* $VF was: spr㈫⃡⅞ */(
               (biginteger1 = sprsaea.spr_uFEFF__u2014__u215F_/* $VF was: spr﻿—⅟ */(this.spr_u2026_.bitLength())).modPow(this.spr_u00B6_, this.spr_u2026_), biginteger
            ),
            this.spr_u2026_
         );
      }

      BigInteger biginteger2;
      sprkvda sprkvda;
      if (this.spr_u203C_) {
         BigInteger biginteger3 = biginteger.modPow(this.spr_u201C_, this.spr_u00AE_);
         BigInteger biginteger4;
         if (sprsaea.spr_u2588__u215E_/* $VF was: spr█⅞ */(biginteger4 = biginteger.modPow(this.spr_u2021_, this.spr_u2122_), biginteger3)) {
            BigInteger biginteger5 = sprsaea.spr_u25A7__u215E_/* $VF was: spr▧⅞ */(
               this.spr_u00AE_,
               sprsaea.spr_u2553__u215E_/* $VF was: spr╓⅞ */(
                  sprsaea.spr_u322B__u20E1__u215E_/* $VF was: spr㈫⃡⅞ */(sprsaea.spr_u25A7__u215E_/* $VF was: spr▧⅞ */(biginteger4, biginteger3), this.spr_u2031_), this.spr_u00AE_
               )
            );
            biginteger2 = sprsaea.spr_u2327__u215F_/* $VF was: spr⌧⅟ */(biginteger4, sprsaea.spr_u322B__u20E1__u215E_/* $VF was: spr㈫⃡⅞ */(this.spr_u2122_, biginteger5));
         } else {
            BigInteger biginteger6 = sprsaea.spr_u2553__u215E_/* $VF was: spr╓⅞ */(
               sprsaea.spr_u322B__u20E1__u215E_/* $VF was: spr㈫⃡⅞ */(sprsaea.spr_u25A7__u215E_/* $VF was: spr▧⅞ */(biginteger3, biginteger4), this.spr_u2031_), this.spr_u00AE_
            );
            biginteger2 = sprsaea.spr_u2327__u215F_/* $VF was: spr⌧⅟ */(biginteger4, sprsaea.spr_u322B__u20E1__u215E_/* $VF was: spr㈫⃡⅞ */(this.spr_u2122_, biginteger6));
         }

         sprkvda = this;
      } else {
         if (this.spr_u222F__u215F_/* $VF was: spr∯⅟ */()) {
            throw new sprlcia(
               sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(
                  spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "w\u0001I\u001bS\u0006]HJ\u001aS\u001e[\u001c_HQ\rCHN\u0007\u001a\f_\u000bH\u0011J\u001c\u001a\u001e[\u0004O\r\u0014"
                  )
               )
            );
         }

         biginteger2 = biginteger.modPow(this.spr_u2018_, this.spr_u2026_);
         sprkvda = this;
      }

      if (sprkvda.spr_u00A9_) {
         biginteger2 = sprsaea.spr_u2553__u215E_/* $VF was: spr╓⅞ */(sprsaea.spr_u322B__u20E1__u215E_/* $VF was: spr㈫⃡⅞ */(biginteger2, biginteger1.modInverse(this.spr_u2026_)), this.spr_u2026_);
         biginteger1 = BigInteger.ZERO;
      }

      byte[] abyte1 = this.spr_u2247__u215E_/* $VF was: spr≇⅞ */(biginteger2, this.spr_u251B__u2022_/* $VF was: spr┛• */() >> 3);
      biginteger = BigInteger.ZERO;
      biginteger2 = BigInteger.ZERO;
      return abyte1;
   }

   public boolean spr_u25CD__u215E_/* $VF was: spr◍⅞ */() {
      return this.spr_u00A9_;
   }

   public void spr_u2444__u215E_/* $VF was: spr⑄⅞ */(boolean i) {
      this.spr_u00A9_ = (boolean)i;
   }

   @Override
   public String spr_u25D0__u215B_/* $VF was: spr◐⅛ */() {
      return sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Hd[\u001aJ|Yd+\u001aQRcrb");
   }

   @Override
   public String spr_u2122__u215F_/* $VF was: spr™⅟ */(boolean i) {
      StringBuilder stringbuilder = new StringBuilder();
      sprftha sprftha = this.spr_u2593__u215E_/* $VF was: spr▓⅞ */((boolean)i).spr_u215C__u2530_/* $VF was: spr⅜┰ */();

      try {
         stringbuilder.append(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006:i)q\rC>[\u0004O\r\u0004"));
         stringbuilder.append(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("&zuSo[oD$"));
         stringbuilder.append(sprpkja.spr_u251D__u2021_/* $VF was: spr┝‡ */(sprftha.spr_u201C_));
         stringbuilder.append(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0015%U\fO\u0004O\u001b\u0004"));
         stringbuilder.append(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b_OjXtRtC$"));
         stringbuilder.append(sprpkja.spr_u251D__u2021_/* $VF was: spr┝‡ */(sprftha.spr_u00B6_));
         stringbuilder.append(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006G\u007f\u0010J\u0007T\rT\u001c\u0004"));
         if (i) {
            if (sprftha.spr_u2018_ != null) {
               stringbuilder.append(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("&g$"));
               stringbuilder.append(sprpkja.spr_u251D__u2021_/* $VF was: spr┝‡ */(sprftha.spr_u2018_));
               stringbuilder.append(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u00158\u0004"));
            }

            if (sprftha.spr_u2020_ != null) {
               stringbuilder.append(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("&f$"));
               stringbuilder.append(sprpkja.spr_u251D__u2021_/* $VF was: spr┝‡ */(sprftha.spr_u2020_));
               stringbuilder.append(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u00159\u0004"));
            }

            if (sprftha.spr_u2026_ != null) {
               stringbuilder.append(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b^g$"));
               stringbuilder.append(sprpkja.spr_u251D__u2021_/* $VF was: spr┝‡ */(sprftha.spr_u2026_));
               stringbuilder.append(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006G~8\u0004"));
            }

            if (sprftha.spr_u203C_ != null) {
               stringbuilder.append(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b^f$"));
               stringbuilder.append(sprpkja.spr_u251D__u2021_/* $VF was: spr┝‡ */(sprftha.spr_u203C_));
               stringbuilder.append(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006G~9\u0004"));
            }

            if (sprftha.spr_u201D_ != null) {
               stringbuilder.append(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bSYlRhD\u007ff$"));
               stringbuilder.append(sprpkja.spr_u251D__u2021_/* $VF was: spr┝‡ */(sprftha.spr_u201D_));
               stringbuilder.append(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006Gs\u0006L\rH\u001b_9\u0004"));
            }

            stringbuilder.append(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("&s$"));
            stringbuilder.append(sprpkja.spr_u251D__u2021_/* $VF was: spr┝‡ */(sprftha.spr_u2031_));
            stringbuilder.append(spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0015,\u0004"));
         }

         stringbuilder.append(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b5eIvQRca{[oR$"));
      } catch (sprcqq sprcqq) {
         if (sprftha.spr_u2018_ != null) {
            sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(sprftha.spr_u2018_, 0, sprftha.spr_u2018_.length);
         }

         if (sprftha.spr_u2020_ != null) {
            sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(sprftha.spr_u2020_, 0, sprftha.spr_u2020_.length);
         }

         if (sprftha.spr_u2026_ != null) {
            sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(sprftha.spr_u2026_, 0, sprftha.spr_u2026_.length);
         }

         if (sprftha.spr_u203C_ != null) {
            sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(sprftha.spr_u203C_, 0, sprftha.spr_u203C_.length);
         }

         if (sprftha.spr_u201D_ != null) {
            sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(sprftha.spr_u201D_, 0, sprftha.spr_u201D_.length);
         }

         if (sprftha.spr_u2031_ != null) {
            sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(sprftha.spr_u2031_, 0, sprftha.spr_u2031_.length);
         }

         throw sprcqq;
      }

      return stringbuilder.toString();
   }

   private byte[] spr_u2247__u215E_(BigInteger arg0, int arg1) {
      byte[] var3;
      if ((var3 = sprsaea.spr_u2506__u215F_(arg0)).length >= arg1) {
         return var3;
      } else {
         byte[] var10000 = new byte[arg1];
         boolean var10002 = true;
         byte[] var4 = var10000;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_(sprvvja.spr_u2243__u2158_(var3), 0, sprvvja.spr_u2243__u2158_(var4), arg1 - var3.length, var3.length);
         sprjgga.spr_u252E__u2242_(var3, 0, var3.length);
         return var4;
      }
   }

   private void spr_u2503_() {
      int var1 = this.spr_u251B__u2022_() + 1 >> 1;
      int var2 = this.spr_u251B__u2022_() - var1;
      long var3 = 17L;
      this.spr_u00B6_ = sprsaea.spr_u2440__u215F_(17L);

      do {
         this.spr_u00AE_ = sprsaea.spr_u2242__u215F_(var1);
      } while(sprsaea.spr_u2243__u215E_(this.spr_u00AE_, var3) == 1);

      sprkvda var10000 = this;

      while(true) {
         var10000.spr_u2122_ = sprsaea.spr_u2242__u215F_(var2);
         if (sprsaea.spr_u2243__u215E_(this.spr_u2122_, var3) != 1 && !sprsaea.spr_u21C6__u215E_(this.spr_u00AE_, this.spr_u2122_)) {
            this.spr_u2026_ = sprsaea.spr_u322B__u20E1__u215E_(this.spr_u00AE_, this.spr_u2122_);
            if (this.spr_u2026_.bitLength() == this.spr_u251B__u2022_()) {
               BigInteger var5 = sprsaea.spr_u25A7__u215E_(this.spr_u00AE_, sprsaea.spr_u2440__u215F_(1L));
               BigInteger var6 = sprsaea.spr_u25A7__u215E_(this.spr_u2122_, sprsaea.spr_u2440__u215F_(1L));
               BigInteger var7 = sprsaea.spr_u322B__u20E1__u215E_(var5, var6);
               this.spr_u2018_ = this.spr_u00B6_.modInverse(var7);
               this.spr_u201C_ = sprsaea.spr_u2553__u215E_(this.spr_u2018_, var5);
               this.spr_u2021_ = sprsaea.spr_u2553__u215E_(this.spr_u2018_, var6);
               this.spr_u2031_ = this.spr_u2122_.modInverse(this.spr_u00AE_);
               this.spr_u2020_ = true;
               this.spr_u203C_ = true;
               if (this.spr_u201D_ != null) {
                  this.spr_u2022_.spr_u2508__u215F_(this, (sprrgn)null);
               }

               return;
            }

            if (sprsaea.spr_u25A5__u215E_(this.spr_u00AE_, this.spr_u2122_)) {
               var10000 = this;
               this.spr_u00AE_ = this.spr_u2122_;
               continue;
            }
         }

         var10000 = this;
      }
   }

   public static com.spire.presentation.packages.sprktda spr_u250B__u215F_(com.spire.presentation.packages.sprkvda arg0, com.spire.presentation.packages.sprktda arg1) {
      arg0.spr_u2022_ = arg1;
      return arg1;
   }


   public sprkvda() {
      this((int)(1024));
      return;
   }

   public sprkvda(int arg0) {
      super();
      this.spr_u203C_ = ((0 & 1) != 0);
      this.spr_u00A9_ = ((1 & 1) != 0);
      this.spr_u2020_ = ((0 & 1) != 0);
      this.spr_u2046_ = ((0 & 1) != 0);
      com.spire.presentation.packages.sprhbea recoveredValue1 = new com.spire.presentation.packages.sprhbea((com.spire.presentation.packages.sprkvda)(this));
      this.spr_u201D_ = (com.spire.presentation.packages.sprlyq<com.spire.presentation.packages.sprktda>)(recoveredValue1);
      com.spire.presentation.packages.sprfuha[] recoveredValue2 = new com.spire.presentation.packages.sprfuha[1];
      ((com.spire.presentation.packages.sprcxda)(this)).spr_u2031_ = recoveredValue2;
      com.spire.presentation.packages.sprfuha[] recoveredValue3 = ((com.spire.presentation.packages.sprcxda)(this)).spr_u2031_;
      com.spire.presentation.packages.sprfuha recoveredValue5 = new com.spire.presentation.packages.sprfuha((int)(384), (int)(16384), (int)(8));
      ((java.lang.Object[])(recoveredValue3))[0] = recoveredValue5;
      super.spr_u2339__u215F_((int)(arg0));
      return;
   }
}
