package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprcjia;
import com.spire.presentation.packages.sprhaia;
import com.spire.presentation.packages.sprhmaa;
import com.spire.presentation.packages.sprhyda;
import com.spire.presentation.packages.sprjeq;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprkgka;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprlcia;
import com.spire.presentation.packages.sprofia;
import com.spire.presentation.packages.sprory;
import com.spire.presentation.packages.sprpzda;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrdia;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprxcja;
import com.spire.presentation.packages.sprzea;
import com.spire.presentation.packages.sprzxda;
public abstract class sprcwha implements sprzea {
   public sprpzda spr_u2022_;
   private boolean spr_u00AE_ = false;
   private int spr_u00A9_;
   private byte[] spr_u2019_;
   private byte[] spr_u00B6_;
   private int spr_u201C_;
   private sprhaia spr_u2018_;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private boolean spr_u203C_;
   public boolean spr_u201D_;
   private byte[] spr_u2031_;

   public void spr_u3020__u222C__uFEFF__u2014_/* $VF was: spr〠∬﻿— */(byte[] abyte, byte[] abyte1) {
      int i;
      if (this.spr_u201D_) {
         for (int k1 = i = 0; k1 < this.spr_u00A9_; k1 = i) {
            k1 = 0;
            this.spr_uFE34__u222C__uFEFF__u2014_/* $VF was: spr︴∬﻿— */(this.spr_u2019_, this.spr_u2026_);

            for (int j = 0; k1 < this.spr_u2020_; k1 = j) {
               int l1 = j + i;
               byte b1 = (byte)(this.spr_u2026_[j] & 0xFF ^ abyte[j + i] & 0xFF);
               j++;
               abyte1[l1] = b1;
            }

            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_), this.spr_u2020_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_), 0, this.spr_u201C_ - this.spr_u2020_
            );
            sprvvja sprvvjax = sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1);
            int i1 = i;
            sprvvja sprvvjax__local36_21 = sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_);
            int i2 = this.spr_u201C_ - this.spr_u2020_;
            i++;
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvjax__local36_21, i1, sprvvjax__local36_21, i2, this.spr_u2020_);
         }
      } else {
         for (int l = i = 0; l < this.spr_u00A9_; l = ++i) {
            l = 0;
            this.spr_u201D_ = true;
            this.spr_uFE34__u222C__uFEFF__u2014_/* $VF was: spr︴∬﻿— */(this.spr_u2019_, this.spr_u2026_);
            this.spr_u201D_ = false;
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_), this.spr_u2020_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_), 0, this.spr_u201C_ - this.spr_u2020_
            );
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_), this.spr_u201C_ - this.spr_u2020_, this.spr_u2020_
            );

            for (int k = 0; l < this.spr_u2020_; l = k) {
               int j1 = k + i;
               byte b0 = (byte)(this.spr_u2026_[k] & 0xFF ^ abyte[k + i] & 0xFF);
               k++;
               abyte1[j1] = b0;
            }
         }
      }
   }

   public sprcwha(sprpzda sprpzda, boolean i, byte[] abyte) {
      this.spr_u2022_ = sprpzda;
      this.spr_u201D_ = (boolean)i;
      this.spr_u201C_ = this.spr_u2022_.spr_u257C_/* $VF was: spr╼ */() >> 3;
      if ((abyte == null ? (abyte = sprhyda.spr_u232B__u215F_/* $VF was: spr⌫⅟ */(this.spr_u201C_)) : (abyte = (byte[])abyte.clone())).length < this.spr_u201C_) {
         String s1 = sprhmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("qI\u0018vK?LpW?KrYsT?\u0010d\bb\u0018}Ak]l\u00113\u0018vL?KwWjT{\u0018}]?C.E?ZfLzK?TpVx\u0016");
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = abyte.length;
         aobject[1] = this.spr_u201C_;
         String s = sprzxda.spr_u232D__u215F_/* $VF was: spr⌭⅟ */(s1, aobject);
         throw new sprlcia(s);
      }

      byte[] abyte2 = new byte[this.spr_u201C_];
      boolean flag1 = true;
      this.spr_u2019_ = abyte2;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_), 0, Math.min(this.spr_u201C_, abyte.length)
      );
      byte[] abyte3 = new byte[this.spr_u201C_];
      boolean flag3 = true;
      this.spr_u2026_ = abyte3;
      this.spr_u2020_ = this.spr_u2022_.spr_u21C7__u215E_/* $VF was: spr⇇⅞ */() >> 3;
      if (this.spr_u2020_ != 0) {
         this.spr_u00A9_ = this.spr_u201C_ / this.spr_u2020_;
      }

      byte[] abyte1 = new byte[this.spr_u201C_];
      boolean flag2 = true;
      this.spr_u2031_ = abyte1;
      abyte2 = new byte[this.spr_u201C_];
      flag1 = true;
      this.spr_u00B6_ = abyte2;
   }

   public void spr_u2519__u222C__uFEFF__u2014_/* $VF was: spr┙∬﻿— */(byte[] abyte, byte[] abyte1) {
      throw new sprlcia(sprory.spr_u2156__u201C_/* $VF was: spr⅖“ */("cys\rI^N\nT\rSXP]O_THD\rBT\u0000YHH\u0000KRLMHWBRF"));
   }

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      return this.spr_u201C_;
   }

   @Override
   public boolean spr_u25A4__u2018_/* $VF was: spr▤‘ */() {
      return true;
   }

   public void spr_u222C__u222C__uFEFF__u2014_/* $VF was: spr∬∬﻿— */(byte[] abyte, byte[] abyte1) {
      if (this.spr_u201D_) {
         int j;
         for (int k = j = 0; k < this.spr_u201C_; k = j) {
            int l = j;
            byte b0 = (byte)(this.spr_u2019_[j] ^ abyte[j]);
            j++;
            this.spr_u2019_[l] = b0;
         }

         this.spr_uFE34__u222C__uFEFF__u2014_/* $VF was: spr︴∬﻿— */(this.spr_u2019_, abyte1);
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_), 0, this.spr_u201C_);
      } else {
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 0, this.spr_u201C_);
         int i1 = 0;
         this.spr_uFE34__u222C__uFEFF__u2014_/* $VF was: spr︴∬﻿— */(abyte, abyte1);

         for (int i = 0; i1 < this.spr_u201C_; i1 = i) {
            int j1 = i;
            byte b1 = (byte)(abyte1[i] ^ this.spr_u2019_[i]);
            i++;
            abyte1[j1] = b1;
         }

         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_), 0, this.spr_u201C_);
      }
   }

   public void spr_u25A0__u222C__uFEFF__u2014_/* $VF was: spr■∬﻿— */(byte[] abyte, byte[] abyte1) {
      throw new sprlcia(sprory.spr_u2156__u201C_/* $VF was: spr⅖“ */("okb\rI^N\nT\rSXP]O_THD\rBT\u0000YHH\u0000KRLMHWBRF"));
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u00AE_) {
         if (i) {
            sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(this.spr_u2019_, 0, this.spr_u201C_);
            this.spr_u2019_ = null;
            sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(this.spr_u2026_, 0, this.spr_u201C_);
            this.spr_u2026_ = null;
         }

         this.spr_u00AE_ = true;
      }
   }

   public abstract void spr_uFE34__u222C__uFEFF__u2014_/* $VF was: spr︴∬﻿— */(byte[] abyte, byte[] abyte1);

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
      sprxcja.spr_u2526__u232C__uFEFF__u2014_/* $VF was: spr┦⌬﻿— */(this);
   }

   public void spr_u232C__u222C__uFEFF__u2014_/* $VF was: spr⌬∬﻿— */(byte[] abyte, byte[] abyte1) {
      switch (this.spr_u2022_.spr_u253A__uFE34_/* $VF was: spr┺︴ */()) {
         case 1:

            this.spr_u222C__u222C__uFEFF__u2014_/* $VF was: spr∬∬﻿— */(abyte, abyte1);
            return;
         case 2:
            this.spr_uFE34__u222C__uFEFF__u2014_/* $VF was: spr︴∬﻿— */(abyte, abyte1);
            return;
         case 3:
            this.spr_u25A0__u222C__uFEFF__u2014_/* $VF was: spr■∬﻿— */(abyte, abyte1);
            return;
         case 4:
            this.spr_u3020__u222C__uFEFF__u2014_/* $VF was: spr〠∬﻿— */(abyte, abyte1);
            return;
         case 5:
            this.spr_u2519__u222C__uFEFF__u2014_/* $VF was: spr┙∬﻿— */(abyte, abyte1);
            return;
         default:
            throw new sprrdia(
               new StringBuilder()
                  .insert(0, sprhmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("mqSpOq\u0018\\QoPzJRW{]"))
                  .append(sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprcjia.class, this.spr_u2022_.spr_u253A__uFE34_/* $VF was: spr┺︴ */()))
                  .toString()
            );
      }
   }

   @Override
   public byte[] spr_u222D__u2019_(byte[] arg0, int arg1, int arg2) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u00AE_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprofia recoveredValue4 = new com.spire.presentation.packages.sprofia((java.lang.String)((com.spire.presentation.packages.sprory.spr_u2156__u201C_((java.lang.String)(("oOJHCY\u0000DS\rDDS]O^EI"))))));
         throw recoveredValue4;
      }
      this.spr_u250A__u215E_((byte[])(arg0), (int)(arg1), (int)(arg2));
      boolean recoveredValue5 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201D_;
      if (!((recoveredValue5 ? 1 : 0) == 0)) {
         byte[] recoveredValue6 = this.spr_u25A9__u222C__uFEFF__u2014_((byte[])(arg0), (int)(arg1), (int)(arg2));
         return (byte[])(recoveredValue6);
      }
      byte[] recoveredValue7 = this.spr_u2021__u222D__uFEFF__u2014_((byte[])(arg0), (int)(arg1), (int)(arg2));
      return (byte[])(recoveredValue7);
   }

   @Override
   public int spr_u2555__u2019_/* $VF was: spr╕’ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (this.spr_u00AE_) {
         throw new sprofia(sprhmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("PZu]|L?Ql\u0018{QlHpKz\\"));
      }

      this.spr_u250A__u215E_/* $VF was: spr┊⅞ */(abyte, i, j);
      if (abyte1 == null) {
         throw new sprkyja(sprory.spr_u2156__u201C_/* $VF was: spr⅖“ */("OXT]UYbXFKE_"));
      }

      if (k < 0) {
         throw new sprawja(sprhmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("pMkHjLP^yKzL"), sprory.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0000\u001d"));
      }

      int l = abyte1.length - j - k;
      if (this.spr_u201D_ || 0 <= l || this.spr_u2022_.spr_u322C__u20DD__u222F_/* $VF was: spr㈬⃝∯ */() != 1 && this.spr_u2022_.spr_u322C__u20DD__u222F_/* $VF was: spr㈬⃝∯ */() != 3) {
         if (this.spr_u2019__u222C__uFEFF__u2014_/* $VF was: spr’∬﻿— */()) {
            if (0 > l + this.spr_u201C_) {
               throw new sprlcia(
                  sprhmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("pMkHjL]My^zJ"), sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprory.spr_u2156__u201C_/* $VF was: spr⅖“ */("o[E_FAOZ"))
               );
            }
         } else if (0 > l) {
            if (abyte.length - i - abyte1.length != this.spr_u201C_) {
               throw new sprlcia(
                  sprhmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("pMkHjL]My^zJ"), sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprory.spr_u2156__u201C_/* $VF was: spr⅖“ */("o[E_FAOZ"))
               );
            }

            j = abyte1.length - k;
            return this.spr_u2109__u215E_/* $VF was: spr℉⅞ */(abyte, i, j, abyte1, k);
         }

         return this.spr_u2109__u215E_/* $VF was: spr℉⅞ */(abyte, i, j, abyte1, k);
      } else {
         throw new sprlcia(sprhmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("pMkHjL]My^zJ"), sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprory.spr_u2156__u201C_/* $VF was: spr⅖“ */("o[E_FAOZ")));
      }
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      return this.spr_u201C_;
   }

   @Override
   public boolean spr_u2500__u2018_/* $VF was: spr─‘ */() {
      return false;
   }

   private /* synthetic */ void spr_u250A__u215E_(byte[] arg0, int arg1, int arg2) {
        if (arg0 == null) {
            throw new sprkyja(sprory.spr_u2156__u201C_((String)"DN]UYbXFKE_"));
        }
        if (arg1 < 0) {
            throw new sprawja(sprhmaa.spr_u2156__u201C_((String)"QqHjLP^yKzL"), sprory.spr_u2156__u201C_((String)"\u0011\u0000\u001d"));
        }
        if (arg2 < 0) {
            throw new sprawja(sprhmaa.spr_u2156__u201C_((String)"vVoMk{pMqL"), sprory.spr_u2156__u201C_((String)"\u0011\u0000\u001d"));
        }
        if (arg1 > arg0.length - arg2) {
            throw new sprquha(new StringBuilder().insert(0, sprhmaa.spr_u2156__u201C_((String)"QqHjL]My^zJ\u00122OYmYr]k]m\u0018qYr]%\u0018")).append(sprzxda.spr_u250D__u215E_((String)sprory.spr_u2156__u201C_((String)"o[E_FAOZ"))).toString());
        }
    }

   private /* synthetic */ int spr_u2109__u215E_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) {
        int n;
        sprcwha sprcwha2;
        int n2;
        int n3 = arg1;
        if (arg2 != this.spr_u201C_) {
            if (arg2 % this.spr_u201C_ != 0) {
                throw new sprlcia(sprhmaa.spr_u2156__u201C_((String)"qqN~Tv\\?QqHjL?ZsW|S?KvBz\u0016"));
            }
            n2 = arg2 / this.spr_u201C_;
            sprcwha2 = this;
        } else {
            n2 = 1;
            sprcwha2 = this;
        }
        if (sprcwha2.spr_u2019__u222C__uFEFF__u2014_()) {
            --n2;
        }
        int n4 = 0;
        if (this.spr_u203C_) {
            sprcwha sprcwha3 = this;
            sprcwha sprcwha4 = this;
            sprcwha3.spr_u232C__u222C__uFEFF__u2014_(sprcwha4.spr_u2031_, sprcwha4.spr_u00B6_);
            sprkgka.spr_u2594__u2447__uFEFF__u2014_((sprvvja)sprvvja.spr_u2243__u2158_((Object)sprcwha3.spr_u00B6_), (int)0, (sprvvja)sprvvja.spr_u2243__u2158_((Object)arg3), (int)arg4, (int)this.spr_u201C_);
            arg4 += this.spr_u201C_;
            n4 += this.spr_u201C_;
            sprcwha3.spr_u203C_ = false;
        }
        int n5 = n = 0;
        while (n5 < n2) {
            int n6 = n3;
            sprkgka.spr_u2594__u2447__uFEFF__u2014_((sprvvja)sprvvja.spr_u2243__u2158_((Object)arg0), (int)n6, (sprvvja)sprvvja.spr_u2243__u2158_((Object)this.spr_u2031_), (int)0, (int)this.spr_u201C_);
            sprcwha sprcwha5 = this;
            this.spr_u232C__u222C__uFEFF__u2014_(this.spr_u2031_, sprcwha5.spr_u00B6_);
            sprkgka.spr_u2594__u2447__uFEFF__u2014_((sprvvja)sprvvja.spr_u2243__u2158_((Object)sprcwha5.spr_u00B6_), (int)0, (sprvvja)sprvvja.spr_u2243__u2158_((Object)arg3), (int)arg4, (int)this.spr_u201C_);
            n3 = n6 + this.spr_u201C_;
            arg4 += this.spr_u201C_;
            n4 += this.spr_u201C_;
            n5 = ++n;
        }
        if (this.spr_u2019__u222C__uFEFF__u2014_()) {
            sprkgka.spr_u2594__u2447__uFEFF__u2014_((sprvvja)sprvvja.spr_u2243__u2158_((Object)arg0), (int)n3, (sprvvja)sprvvja.spr_u2243__u2158_((Object)this.spr_u2031_), (int)0, (int)this.spr_u201C_);
            this.spr_u203C_ = true;
        }
        return n4;
    }

   private /* synthetic */ boolean spr_u2019__u222C__uFEFF__u2014_() {
        return !this.spr_u201D_ && this.spr_u2022_.spr_u322C__u20DD__u222F_() != 1 && this.spr_u2022_.spr_u322C__u20DD__u222F_() != 3;
    }

   private byte[] spr_u25A9__u222C__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
      int recoveredValue1 = (arg2 / recoveredValue0);
      int recoveredValue2 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
      int recoveredValue3 = (recoveredValue1 * recoveredValue2);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (arg2 - recoveredValue4);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = recoveredValue4;
      com.spire.presentation.packages.sprpzda recoveredValue8 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprpzda)(recoveredValue8)).spr_u322C__u20DD__u222F_();
      switch (recoveredValue9) {
         case 2: case 4: case 5: {
         int recoveredValue10 = (int)(recoveredValue7);
         looprecoveredValue11: while (true) {
            if (0 != 0) {
               int recoveredValue12 = (int)(recoveredValue10);
               recoveredValue10 = recoveredValue12;
               continue looprecoveredValue11;
            } else {
               int recoveredValue13 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
               int recoveredValue14 = (recoveredValue10 + recoveredValue13);
               int recoveredValue15 = recoveredValue14;
               byte[] recoveredValue16 = new byte[recoveredValue14];
               byte[] recoveredValue17 = recoveredValue16;
               int recoveredValue18 = 0;
               int recoveredValue19 = (int)(arg1);
               int recoveredValue20 = (int)(recoveredValue15);
               int recoveredValue21 = (int)(recoveredValue18);
               int recoveredValue22 = (int)(recoveredValue15);
               looprecoveredValue23: while (true) {
                  int recoveredValue24 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                  if (recoveredValue22 <= recoveredValue24) {
                     int recoveredValue25 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                     int recoveredValue26 = (recoveredValue25 - recoveredValue6);
                     byte recoveredValue27 = (byte)(recoveredValue26);
                     byte recoveredValue28 = recoveredValue27;
                     com.spire.presentation.packages.sprpzda recoveredValue29 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
                     int recoveredValue30 = ((com.spire.presentation.packages.sprpzda)(recoveredValue29)).spr_u322C__u20DD__u222F_();
                     switch (recoveredValue30) {
                        case 2: {
                        if (0 != 0) {
                           byte[] recoveredValue31 = (byte[])(recoveredValue17);
                           looprecoveredValue32: while (true) {
                              if (0 != 0) {
                                 byte[] recoveredValue33 = (byte[])(recoveredValue31);
                                 recoveredValue31 = recoveredValue33;
                                 continue looprecoveredValue32;
                              } else {
                                 int recoveredValue34 = recoveredValue31.length;
                                 int recoveredValue35 = recoveredValue34;
                                 int recoveredValue36 = (int)(recoveredValue35);
                                 looprecoveredValue37: while (true) {
                                    int recoveredValue38 = recoveredValue36 + (-1);
                                    int recoveredValue39 = recoveredValue17.length;
                                    int recoveredValue40 = (recoveredValue28 & 255);
                                    int recoveredValue41 = (recoveredValue39 - recoveredValue40);
                                    if (recoveredValue38 < recoveredValue41) {
                                       com.spire.presentation.packages.sprvvja recoveredValue42 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
                                       com.spire.presentation.packages.sprvvja recoveredValue43 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue17));
                                       com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue42), (int)(recoveredValue19), (com.spire.presentation.packages.sprvvja)(recoveredValue43), (int)(recoveredValue4), (int)(recoveredValue6));
                                       int recoveredValue44 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                                       int recoveredValue45 = this.spr_u2109__u215E_((byte[])(recoveredValue17), (int)(recoveredValue4), (int)(recoveredValue44), (byte[])(recoveredValue17), (int)(recoveredValue4));
                                       return (byte[])(recoveredValue17);
                                    } else {
                                       recoveredValue17[recoveredValue38] = recoveredValue28;
                                       int recoveredValue46 = (int)(recoveredValue38);
                                       recoveredValue36 = recoveredValue46;
                                       continue looprecoveredValue37;
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue47 = recoveredValue17.length;
                           int recoveredValue48 = recoveredValue47;
                           int recoveredValue49 = (int)(recoveredValue48);
                           looprecoveredValue50: while (true) {
                              int recoveredValue51 = recoveredValue49 + (-1);
                              int recoveredValue52 = recoveredValue17.length;
                              int recoveredValue53 = (recoveredValue28 & 255);
                              int recoveredValue54 = (recoveredValue52 - recoveredValue53);
                              if (recoveredValue51 < recoveredValue54) {
                                 com.spire.presentation.packages.sprvvja recoveredValue55 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
                                 com.spire.presentation.packages.sprvvja recoveredValue56 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue17));
                                 com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue55), (int)(recoveredValue19), (com.spire.presentation.packages.sprvvja)(recoveredValue56), (int)(recoveredValue4), (int)(recoveredValue6));
                                 int recoveredValue57 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                                 int recoveredValue58 = this.spr_u2109__u215E_((byte[])(recoveredValue17), (int)(recoveredValue4), (int)(recoveredValue57), (byte[])(recoveredValue17), (int)(recoveredValue4));
                                 return (byte[])(recoveredValue17);
                              } else {
                                 recoveredValue17[recoveredValue51] = recoveredValue28;
                                 int recoveredValue59 = (int)(recoveredValue51);
                                 recoveredValue49 = recoveredValue59;
                                 continue looprecoveredValue50;
                              }
                           }
                        }
                        }
                        case 3: default: {
                        int recoveredValue60 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                        int recoveredValue61 = this.spr_u2109__u215E_((byte[])(arg0), (int)(recoveredValue19), (int)(recoveredValue60), (byte[])(recoveredValue17), (int)(recoveredValue21));
                        return (byte[])(recoveredValue17);
                        }
                        case 4: {
                        int recoveredValue62 = recoveredValue17.length;
                        int recoveredValue63 = (recoveredValue62 - 1);
                        recoveredValue17[recoveredValue63] = recoveredValue28;
                        com.spire.presentation.packages.sprvvja recoveredValue64 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
                        com.spire.presentation.packages.sprvvja recoveredValue65 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue17));
                        com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue64), (int)(recoveredValue19), (com.spire.presentation.packages.sprvvja)(recoveredValue65), (int)(recoveredValue4), (int)(recoveredValue6));
                        int recoveredValue66 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                        int recoveredValue67 = this.spr_u2109__u215E_((byte[])(recoveredValue17), (int)(recoveredValue4), (int)(recoveredValue66), (byte[])(recoveredValue17), (int)(recoveredValue4));
                        return (byte[])(recoveredValue17);
                        }
                        case 5: {
                        int recoveredValue68 = recoveredValue17.length;
                        int recoveredValue69 = (recoveredValue28 & 255);
                        int recoveredValue70 = (recoveredValue68 - recoveredValue69);
                        int recoveredValue71 = (recoveredValue28 & 255);
                        int recoveredValue72 = (recoveredValue71 - 1);
                        this.spr_u258B__u222C__uFEFF__u2014_((byte[])(recoveredValue17), (int)(recoveredValue70), (int)(recoveredValue72));
                        int recoveredValue73 = recoveredValue17.length;
                        int recoveredValue74 = (recoveredValue73 - 1);
                        recoveredValue17[recoveredValue74] = recoveredValue28;
                        com.spire.presentation.packages.sprvvja recoveredValue75 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
                        com.spire.presentation.packages.sprvvja recoveredValue76 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue17));
                        com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue75), (int)(recoveredValue19), (com.spire.presentation.packages.sprvvja)(recoveredValue76), (int)(recoveredValue4), (int)(recoveredValue6));
                        int recoveredValue77 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                        int recoveredValue78 = this.spr_u2109__u215E_((byte[])(recoveredValue17), (int)(recoveredValue4), (int)(recoveredValue77), (byte[])(recoveredValue17), (int)(recoveredValue4));
                        return (byte[])(recoveredValue17);
                        }
                     }
                  } else {
                     int recoveredValue79 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                     int recoveredValue80 = this.spr_u2109__u215E_((byte[])(arg0), (int)(recoveredValue19), (int)(recoveredValue79), (byte[])(recoveredValue17), (int)(recoveredValue21));
                     int recoveredValue81 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                     int recoveredValue82 = (recoveredValue19 + recoveredValue81);
                     int recoveredValue83 = recoveredValue82;
                     int recoveredValue84 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                     int recoveredValue85 = (recoveredValue21 + recoveredValue84);
                     int recoveredValue86 = recoveredValue85;
                     int recoveredValue87 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                     int recoveredValue88 = (recoveredValue20 - recoveredValue87);
                     int recoveredValue89 = recoveredValue88;
                     int recoveredValue90 = (int)(recoveredValue83);
                     int recoveredValue91 = (int)(recoveredValue89);
                     int recoveredValue92 = (int)(recoveredValue86);
                     int recoveredValue93 = (int)(recoveredValue89);
                     recoveredValue19 = recoveredValue90;
                     recoveredValue20 = recoveredValue91;
                     recoveredValue21 = recoveredValue92;
                     recoveredValue22 = recoveredValue93;
                     continue looprecoveredValue23;
                  }
               }
            }
         }
         }
         case 3: default: {
         if (!(arg2 != 0)) {
            byte[] recoveredValue94 = new byte[0];
            return (byte[])(recoveredValue94);
         }
         if (recoveredValue6 == 0) {
            byte[] recoveredValue95 = new byte[recoveredValue7];
            byte[] recoveredValue96 = recoveredValue95;
            int recoveredValue97 = 0;
            int recoveredValue98 = (int)(arg1);
            int recoveredValue99 = (int)(recoveredValue7);
            int recoveredValue100 = (int)(recoveredValue97);
            int recoveredValue101 = (int)(recoveredValue7);
            looprecoveredValue102: while (true) {
               int recoveredValue103 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
               if (recoveredValue101 <= recoveredValue103) {
                  int recoveredValue104 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                  int recoveredValue105 = (recoveredValue104 - recoveredValue6);
                  byte recoveredValue106 = (byte)(recoveredValue105);
                  byte recoveredValue107 = recoveredValue106;
                  com.spire.presentation.packages.sprpzda recoveredValue108 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
                  int recoveredValue109 = ((com.spire.presentation.packages.sprpzda)(recoveredValue108)).spr_u322C__u20DD__u222F_();
                  switch (recoveredValue109) {
                     case 2: {
                     if (0 != 0) {
                        byte[] recoveredValue110 = (byte[])(recoveredValue96);
                        looprecoveredValue111: while (true) {
                           if (0 != 0) {
                              byte[] recoveredValue112 = (byte[])(recoveredValue110);
                              recoveredValue110 = recoveredValue112;
                              continue looprecoveredValue111;
                           } else {
                              int recoveredValue113 = recoveredValue110.length;
                              int recoveredValue114 = recoveredValue113;
                              int recoveredValue115 = (int)(recoveredValue114);
                              looprecoveredValue116: while (true) {
                                 int recoveredValue117 = recoveredValue115 + (-1);
                                 int recoveredValue118 = recoveredValue96.length;
                                 int recoveredValue119 = (recoveredValue107 & 255);
                                 int recoveredValue120 = (recoveredValue118 - recoveredValue119);
                                 if (recoveredValue117 < recoveredValue120) {
                                    com.spire.presentation.packages.sprvvja recoveredValue121 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
                                    com.spire.presentation.packages.sprvvja recoveredValue122 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue96));
                                    com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue121), (int)(recoveredValue98), (com.spire.presentation.packages.sprvvja)(recoveredValue122), (int)(recoveredValue4), (int)(recoveredValue6));
                                    int recoveredValue123 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                                    int recoveredValue124 = this.spr_u2109__u215E_((byte[])(recoveredValue96), (int)(recoveredValue4), (int)(recoveredValue123), (byte[])(recoveredValue96), (int)(recoveredValue4));
                                    return (byte[])(recoveredValue96);
                                 } else {
                                    recoveredValue96[recoveredValue117] = recoveredValue107;
                                    int recoveredValue125 = (int)(recoveredValue117);
                                    recoveredValue115 = recoveredValue125;
                                    continue looprecoveredValue116;
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue126 = recoveredValue96.length;
                        int recoveredValue127 = recoveredValue126;
                        int recoveredValue128 = (int)(recoveredValue127);
                        looprecoveredValue129: while (true) {
                           int recoveredValue130 = recoveredValue128 + (-1);
                           int recoveredValue131 = recoveredValue96.length;
                           int recoveredValue132 = (recoveredValue107 & 255);
                           int recoveredValue133 = (recoveredValue131 - recoveredValue132);
                           if (recoveredValue130 < recoveredValue133) {
                              com.spire.presentation.packages.sprvvja recoveredValue134 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
                              com.spire.presentation.packages.sprvvja recoveredValue135 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue96));
                              com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue134), (int)(recoveredValue98), (com.spire.presentation.packages.sprvvja)(recoveredValue135), (int)(recoveredValue4), (int)(recoveredValue6));
                              int recoveredValue136 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                              int recoveredValue137 = this.spr_u2109__u215E_((byte[])(recoveredValue96), (int)(recoveredValue4), (int)(recoveredValue136), (byte[])(recoveredValue96), (int)(recoveredValue4));
                              return (byte[])(recoveredValue96);
                           } else {
                              recoveredValue96[recoveredValue130] = recoveredValue107;
                              int recoveredValue138 = (int)(recoveredValue130);
                              recoveredValue128 = recoveredValue138;
                              continue looprecoveredValue129;
                           }
                        }
                     }
                     }
                     case 3: default: {
                     int recoveredValue139 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                     int recoveredValue140 = this.spr_u2109__u215E_((byte[])(arg0), (int)(recoveredValue98), (int)(recoveredValue139), (byte[])(recoveredValue96), (int)(recoveredValue100));
                     return (byte[])(recoveredValue96);
                     }
                     case 4: {
                     int recoveredValue141 = recoveredValue96.length;
                     int recoveredValue142 = (recoveredValue141 - 1);
                     recoveredValue96[recoveredValue142] = recoveredValue107;
                     com.spire.presentation.packages.sprvvja recoveredValue143 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
                     com.spire.presentation.packages.sprvvja recoveredValue144 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue96));
                     com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue143), (int)(recoveredValue98), (com.spire.presentation.packages.sprvvja)(recoveredValue144), (int)(recoveredValue4), (int)(recoveredValue6));
                     int recoveredValue145 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                     int recoveredValue146 = this.spr_u2109__u215E_((byte[])(recoveredValue96), (int)(recoveredValue4), (int)(recoveredValue145), (byte[])(recoveredValue96), (int)(recoveredValue4));
                     return (byte[])(recoveredValue96);
                     }
                     case 5: {
                     int recoveredValue147 = recoveredValue96.length;
                     int recoveredValue148 = (recoveredValue107 & 255);
                     int recoveredValue149 = (recoveredValue147 - recoveredValue148);
                     int recoveredValue150 = (recoveredValue107 & 255);
                     int recoveredValue151 = (recoveredValue150 - 1);
                     this.spr_u258B__u222C__uFEFF__u2014_((byte[])(recoveredValue96), (int)(recoveredValue149), (int)(recoveredValue151));
                     int recoveredValue152 = recoveredValue96.length;
                     int recoveredValue153 = (recoveredValue152 - 1);
                     recoveredValue96[recoveredValue153] = recoveredValue107;
                     com.spire.presentation.packages.sprvvja recoveredValue154 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
                     com.spire.presentation.packages.sprvvja recoveredValue155 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue96));
                     com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue154), (int)(recoveredValue98), (com.spire.presentation.packages.sprvvja)(recoveredValue155), (int)(recoveredValue4), (int)(recoveredValue6));
                     int recoveredValue156 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                     int recoveredValue157 = this.spr_u2109__u215E_((byte[])(recoveredValue96), (int)(recoveredValue4), (int)(recoveredValue156), (byte[])(recoveredValue96), (int)(recoveredValue4));
                     return (byte[])(recoveredValue96);
                     }
                  }
               } else {
                  int recoveredValue158 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                  int recoveredValue159 = this.spr_u2109__u215E_((byte[])(arg0), (int)(recoveredValue98), (int)(recoveredValue158), (byte[])(recoveredValue96), (int)(recoveredValue100));
                  int recoveredValue160 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                  int recoveredValue161 = (recoveredValue98 + recoveredValue160);
                  int recoveredValue162 = recoveredValue161;
                  int recoveredValue163 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                  int recoveredValue164 = (recoveredValue100 + recoveredValue163);
                  int recoveredValue165 = recoveredValue164;
                  int recoveredValue166 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                  int recoveredValue167 = (recoveredValue99 - recoveredValue166);
                  int recoveredValue168 = recoveredValue167;
                  int recoveredValue169 = (int)(recoveredValue162);
                  int recoveredValue170 = (int)(recoveredValue168);
                  int recoveredValue171 = (int)(recoveredValue165);
                  int recoveredValue172 = (int)(recoveredValue168);
                  recoveredValue98 = recoveredValue169;
                  recoveredValue99 = recoveredValue170;
                  recoveredValue100 = recoveredValue171;
                  recoveredValue101 = recoveredValue172;
                  continue looprecoveredValue102;
               }
            }
         } else {
            com.spire.presentation.packages.sprpzda recoveredValue173 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
            int recoveredValue174 = ((com.spire.presentation.packages.sprpzda)(recoveredValue173)).spr_u322C__u20DD__u222F_();
            if (!(recoveredValue174 != 1)) {
               com.spire.presentation.packages.sprlcia recoveredValue178 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprhmaa.spr_u2156__u201C_((java.lang.String)(("vViYsQ{\u0018}Tp[t\u0018s]q_kP"))))));
               throw recoveredValue178;
            }
            int recoveredValue179 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
            int recoveredValue180 = (recoveredValue4 + recoveredValue179);
            byte[] recoveredValue181 = new byte[recoveredValue180];
            byte[] recoveredValue182 = recoveredValue181;
            com.spire.presentation.packages.sprvvja recoveredValue183 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
            com.spire.presentation.packages.sprvvja recoveredValue184 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue182));
            com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue183), (int)(arg1), (com.spire.presentation.packages.sprvvja)(recoveredValue184), (int)(0), (int)(arg2));
            byte[] recoveredValue185 = recoveredValue182;
            int recoveredValue186 = 0;
            int recoveredValue187 = recoveredValue182.length;
            int recoveredValue188 = recoveredValue187;
            int recoveredValue189 = recoveredValue187;
            byte[] recoveredValue190 = new byte[recoveredValue189];
            byte[] recoveredValue191 = recoveredValue190;
            int recoveredValue192 = 0;
            int recoveredValue193 = (int)(recoveredValue186);
            int recoveredValue194 = (int)(recoveredValue189);
            int recoveredValue195 = (int)(recoveredValue192);
            int recoveredValue196 = (int)(recoveredValue189);
            looprecoveredValue197: while (true) {
               int recoveredValue198 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
               if (recoveredValue196 <= recoveredValue198) {
                  int recoveredValue199 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                  int recoveredValue200 = (recoveredValue199 - recoveredValue6);
                  byte recoveredValue201 = (byte)(recoveredValue200);
                  byte recoveredValue202 = recoveredValue201;
                  com.spire.presentation.packages.sprpzda recoveredValue203 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
                  int recoveredValue204 = ((com.spire.presentation.packages.sprpzda)(recoveredValue203)).spr_u322C__u20DD__u222F_();
                  switch (recoveredValue204) {
                     case 2: {
                     if (0 != 0) {
                        byte[] recoveredValue205 = (byte[])(recoveredValue191);
                        looprecoveredValue206: while (true) {
                           if (0 != 0) {
                              byte[] recoveredValue207 = (byte[])(recoveredValue205);
                              recoveredValue205 = recoveredValue207;
                              continue looprecoveredValue206;
                           } else {
                              int recoveredValue208 = recoveredValue205.length;
                              int recoveredValue209 = recoveredValue208;
                              int recoveredValue210 = (int)(recoveredValue209);
                              looprecoveredValue211: while (true) {
                                 int recoveredValue212 = recoveredValue210 + (-1);
                                 int recoveredValue213 = recoveredValue191.length;
                                 int recoveredValue214 = (recoveredValue202 & 255);
                                 int recoveredValue215 = (recoveredValue213 - recoveredValue214);
                                 if (recoveredValue212 < recoveredValue215) {
                                    com.spire.presentation.packages.sprvvja recoveredValue216 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue185));
                                    com.spire.presentation.packages.sprvvja recoveredValue217 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue191));
                                    com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue216), (int)(recoveredValue193), (com.spire.presentation.packages.sprvvja)(recoveredValue217), (int)(recoveredValue4), (int)(recoveredValue6));
                                    int recoveredValue218 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                                    int recoveredValue219 = this.spr_u2109__u215E_((byte[])(recoveredValue191), (int)(recoveredValue4), (int)(recoveredValue218), (byte[])(recoveredValue191), (int)(recoveredValue4));
                                    return (byte[])(recoveredValue191);
                                 } else {
                                    recoveredValue191[recoveredValue212] = recoveredValue202;
                                    int recoveredValue220 = (int)(recoveredValue212);
                                    recoveredValue210 = recoveredValue220;
                                    continue looprecoveredValue211;
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue221 = recoveredValue191.length;
                        int recoveredValue222 = recoveredValue221;
                        int recoveredValue223 = (int)(recoveredValue222);
                        looprecoveredValue224: while (true) {
                           int recoveredValue225 = recoveredValue223 + (-1);
                           int recoveredValue226 = recoveredValue191.length;
                           int recoveredValue227 = (recoveredValue202 & 255);
                           int recoveredValue228 = (recoveredValue226 - recoveredValue227);
                           if (recoveredValue225 < recoveredValue228) {
                              com.spire.presentation.packages.sprvvja recoveredValue229 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue185));
                              com.spire.presentation.packages.sprvvja recoveredValue230 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue191));
                              com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue229), (int)(recoveredValue193), (com.spire.presentation.packages.sprvvja)(recoveredValue230), (int)(recoveredValue4), (int)(recoveredValue6));
                              int recoveredValue231 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                              int recoveredValue232 = this.spr_u2109__u215E_((byte[])(recoveredValue191), (int)(recoveredValue4), (int)(recoveredValue231), (byte[])(recoveredValue191), (int)(recoveredValue4));
                              return (byte[])(recoveredValue191);
                           } else {
                              recoveredValue191[recoveredValue225] = recoveredValue202;
                              int recoveredValue233 = (int)(recoveredValue225);
                              recoveredValue223 = recoveredValue233;
                              continue looprecoveredValue224;
                           }
                        }
                     }
                     }
                     case 3: default: {
                     int recoveredValue234 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                     int recoveredValue235 = this.spr_u2109__u215E_((byte[])(recoveredValue185), (int)(recoveredValue193), (int)(recoveredValue234), (byte[])(recoveredValue191), (int)(recoveredValue195));
                     return (byte[])(recoveredValue191);
                     }
                     case 4: {
                     int recoveredValue236 = recoveredValue191.length;
                     int recoveredValue237 = (recoveredValue236 - 1);
                     recoveredValue191[recoveredValue237] = recoveredValue202;
                     com.spire.presentation.packages.sprvvja recoveredValue238 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue185));
                     com.spire.presentation.packages.sprvvja recoveredValue239 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue191));
                     com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue238), (int)(recoveredValue193), (com.spire.presentation.packages.sprvvja)(recoveredValue239), (int)(recoveredValue4), (int)(recoveredValue6));
                     int recoveredValue240 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                     int recoveredValue241 = this.spr_u2109__u215E_((byte[])(recoveredValue191), (int)(recoveredValue4), (int)(recoveredValue240), (byte[])(recoveredValue191), (int)(recoveredValue4));
                     return (byte[])(recoveredValue191);
                     }
                     case 5: {
                     int recoveredValue242 = recoveredValue191.length;
                     int recoveredValue243 = (recoveredValue202 & 255);
                     int recoveredValue244 = (recoveredValue242 - recoveredValue243);
                     int recoveredValue245 = (recoveredValue202 & 255);
                     int recoveredValue246 = (recoveredValue245 - 1);
                     this.spr_u258B__u222C__uFEFF__u2014_((byte[])(recoveredValue191), (int)(recoveredValue244), (int)(recoveredValue246));
                     int recoveredValue247 = recoveredValue191.length;
                     int recoveredValue248 = (recoveredValue247 - 1);
                     recoveredValue191[recoveredValue248] = recoveredValue202;
                     com.spire.presentation.packages.sprvvja recoveredValue249 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue185));
                     com.spire.presentation.packages.sprvvja recoveredValue250 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue191));
                     com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue249), (int)(recoveredValue193), (com.spire.presentation.packages.sprvvja)(recoveredValue250), (int)(recoveredValue4), (int)(recoveredValue6));
                     int recoveredValue251 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                     int recoveredValue252 = this.spr_u2109__u215E_((byte[])(recoveredValue191), (int)(recoveredValue4), (int)(recoveredValue251), (byte[])(recoveredValue191), (int)(recoveredValue4));
                     return (byte[])(recoveredValue191);
                     }
                  }
               } else {
                  int recoveredValue253 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                  int recoveredValue254 = this.spr_u2109__u215E_((byte[])(recoveredValue185), (int)(recoveredValue193), (int)(recoveredValue253), (byte[])(recoveredValue191), (int)(recoveredValue195));
                  int recoveredValue255 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                  int recoveredValue256 = (recoveredValue193 + recoveredValue255);
                  int recoveredValue257 = recoveredValue256;
                  int recoveredValue258 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                  int recoveredValue259 = (recoveredValue195 + recoveredValue258);
                  int recoveredValue260 = recoveredValue259;
                  int recoveredValue261 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                  int recoveredValue262 = (recoveredValue194 - recoveredValue261);
                  int recoveredValue263 = recoveredValue262;
                  int recoveredValue264 = (int)(recoveredValue257);
                  int recoveredValue265 = (int)(recoveredValue263);
                  int recoveredValue266 = (int)(recoveredValue260);
                  int recoveredValue267 = (int)(recoveredValue263);
                  recoveredValue193 = recoveredValue264;
                  recoveredValue194 = recoveredValue265;
                  recoveredValue195 = recoveredValue266;
                  recoveredValue196 = recoveredValue267;
                  continue looprecoveredValue197;
               }
            }
         }
         }
      }
   }

   private void spr_u258B__u222C__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
      com.spire.presentation.packages.sprhaia recoveredValue0 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2018_;
      if (recoveredValue0 != null) {
         byte[] recoveredValue1 = new byte[arg2];
         byte[] recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprhaia recoveredValue3 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2018_;
         ((com.spire.presentation.packages.sprhaia)(recoveredValue3)).spr_u2503__u222D__uFEFF__u2014_((byte[])(recoveredValue2));
         com.spire.presentation.packages.sprvvja recoveredValue4 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue2));
         com.spire.presentation.packages.sprvvja recoveredValue5 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
         com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue4), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue5), (int)(arg1), (int)(arg2));
         return;
      } else {
         com.spire.presentation.packages.sprhaia recoveredValue6 = com.spire.presentation.packages.sprhaia.spr_u2447__u203B_();
         ((com.spire.presentation.packages.sprcwha)(this)).spr_u2018_ = recoveredValue6;
         byte[] recoveredValue7 = new byte[arg2];
         byte[] recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprhaia recoveredValue9 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2018_;
         ((com.spire.presentation.packages.sprhaia)(recoveredValue9)).spr_u2503__u222D__uFEFF__u2014_((byte[])(recoveredValue8));
         com.spire.presentation.packages.sprvvja recoveredValue10 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue8));
         com.spire.presentation.packages.sprvvja recoveredValue11 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
         com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue10), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue11), (int)(arg1), (int)(arg2));
         return;
      }
   }

   private byte[] spr_u2021__u222D__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
      int recoveredValue1 = (arg2 % recoveredValue0);
      if (!(recoveredValue1 <= 0)) {
         com.spire.presentation.packages.sprlcia recoveredValue5 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprhmaa.spr_u2156__u201C_((java.lang.String)(("qqN~Tv\\?QqHjL?ZsW|S?KvBz\u0016"))))));
         throw recoveredValue5;
      }
      int recoveredValue6 = arg2;
      boolean recoveredValue7 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u203C_;
      int recoveredValue14;
      joinrecoveredValue8: {
if ((recoveredValue7 ? 1 : 0) == 0) {
         recoveredValue14 = (int)(recoveredValue6);
         break joinrecoveredValue8;
      } else {
         int recoveredValue10 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
         int recoveredValue11 = (recoveredValue6 + recoveredValue10);
         int recoveredValue12 = recoveredValue11;
         recoveredValue14 = (int)(recoveredValue12);
         break joinrecoveredValue8;
      }
      }
      byte[] recoveredValue15 = new byte[recoveredValue14];
      byte[] recoveredValue16 = recoveredValue15;
      int recoveredValue17 = 0;
      int recoveredValue18 = (int)(arg1);
      int recoveredValue19 = (int)(arg2);
      int recoveredValue20 = (int)(recoveredValue17);
      int recoveredValue21 = (int)(arg2);
      looprecoveredValue22: while (true) {
         if (recoveredValue21 <= 0) {
            boolean recoveredValue23 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u203C_;
            int recoveredValue36;
            joinrecoveredValue24: {
      if ((recoveredValue23 ? 1 : 0) == 0) {
               recoveredValue36 = (int)(recoveredValue20);
               break joinrecoveredValue24;
            } else {
               byte[] recoveredValue26 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2031_;
               byte[] recoveredValue27 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u00B6_;
               ((com.spire.presentation.packages.sprcwha)(this)).spr_u232C__u222C__uFEFF__u2014_((byte[])(recoveredValue26), (byte[])(recoveredValue27));
               byte[] recoveredValue28 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u00B6_;
               com.spire.presentation.packages.sprvvja recoveredValue29 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue28));
               com.spire.presentation.packages.sprvvja recoveredValue30 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue16));
               int recoveredValue31 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
               com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue29), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue30), (int)(recoveredValue20), (int)(recoveredValue31));
               int recoveredValue32 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
               int recoveredValue33 = (recoveredValue20 + recoveredValue32);
               int recoveredValue34 = recoveredValue33;
               ((com.spire.presentation.packages.sprcwha)(this)).spr_u203C_ = ((0 & 1) != 0);
               recoveredValue36 = (int)(recoveredValue34);
               break joinrecoveredValue24;
            }
            }
            int recoveredValue43;
            joinrecoveredValue37: {
      if (recoveredValue14 <= 0) {
               recoveredValue43 = (int)(0);
               break joinrecoveredValue37;
            } else {
               int recoveredValue39 = (recoveredValue14 - 1);
               byte recoveredValue40 = recoveredValue16[recoveredValue39];
               int recoveredValue41 = (recoveredValue40 & 255);
               recoveredValue43 = (int)(recoveredValue41);
               break joinrecoveredValue37;
            }
            }
            byte recoveredValue44 = (byte)(recoveredValue43);
            byte recoveredValue45 = recoveredValue44;
            com.spire.presentation.packages.sprpzda recoveredValue46 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
            int recoveredValue47 = ((com.spire.presentation.packages.sprpzda)(recoveredValue46)).spr_u322C__u20DD__u222F_();
            switch (recoveredValue47) {
               case 1: case 3: default: {
               if (!(recoveredValue14 <= 0)) {
                  byte[] recoveredValue48 = new byte[recoveredValue14];
                  byte[] recoveredValue49 = recoveredValue48;
                  com.spire.presentation.packages.sprvvja recoveredValue50 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue16));
                  com.spire.presentation.packages.sprvvja recoveredValue51 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue49));
                  com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue50), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue51), (int)(0), (int)(recoveredValue14));
                  int recoveredValue52 = recoveredValue16.length;
                  com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue16), (int)(0), (int)(recoveredValue52));
                  return (byte[])(recoveredValue49);
               }
               byte[] recoveredValue53 = new byte[0];
               return (byte[])(recoveredValue53);
               }
               case 2: {
               if (0 != 0) {
                  int recoveredValue54 = (int)(recoveredValue14);
                  int recoveredValue55 = (int)(recoveredValue45);
                  looprecoveredValue56: while (true) {
                     if (0 != 0) {
                        int recoveredValue57 = (int)(recoveredValue54);
                        int recoveredValue58 = (int)(recoveredValue55);
                        recoveredValue54 = recoveredValue57;
                        recoveredValue55 = recoveredValue58;
                        continue looprecoveredValue56;
                     } else {
                        joinrecoveredValue59: {
                  if (recoveredValue55 == 0) {
                           com.spire.presentation.packages.sprpzda recoveredValue60 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
                           int recoveredValue61 = ((com.spire.presentation.packages.sprpzda)(recoveredValue60)).spr_u322C__u20DD__u222F_();
                           int recoveredValue62 = (recoveredValue45 & 255);
                           this.spr_u25A5__u222C__uFEFF__u2014_((int)(recoveredValue61), (int)(recoveredValue62), (int)(-1));
                           
                           break joinrecoveredValue59;
                        } else {
                           int recoveredValue64 = (recoveredValue45 & 255);
                           int recoveredValue65 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                           if (recoveredValue64 <= recoveredValue65) {
                              
                              break joinrecoveredValue59;
                           } else {
                              com.spire.presentation.packages.sprpzda recoveredValue67 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
                              int recoveredValue68 = ((com.spire.presentation.packages.sprpzda)(recoveredValue67)).spr_u322C__u20DD__u222F_();
                              int recoveredValue69 = (recoveredValue45 & 255);
                              this.spr_u25A5__u222C__uFEFF__u2014_((int)(recoveredValue68), (int)(recoveredValue69), (int)(-1));
                              
                              break joinrecoveredValue59;
                           }
                        }
                        }
                        int recoveredValue71 = (recoveredValue45 & 255);
                        int recoveredValue72 = (recoveredValue71 - 1);
                        int recoveredValue73 = recoveredValue72;
                        int recoveredValue74 = (int)(recoveredValue73);
                        int recoveredValue75 = (int)(recoveredValue72);
                        looprecoveredValue76: while (true) {
                           if (recoveredValue75 <= 0) {
                              int recoveredValue77 = (recoveredValue45 & 255);
                              int recoveredValue78 = (recoveredValue54 - recoveredValue77);
                              int recoveredValue79 = recoveredValue78;
                              if (!(recoveredValue78 <= 0)) {
                                 byte[] recoveredValue80 = new byte[recoveredValue79];
                                 byte[] recoveredValue81 = recoveredValue80;
                                 com.spire.presentation.packages.sprvvja recoveredValue82 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue16));
                                 com.spire.presentation.packages.sprvvja recoveredValue83 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue81));
                                 com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue82), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue83), (int)(0), (int)(recoveredValue79));
                                 int recoveredValue84 = recoveredValue16.length;
                                 com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue16), (int)(0), (int)(recoveredValue84));
                                 return (byte[])(recoveredValue81);
                              }
                              byte[] recoveredValue85 = new byte[0];
                              return (byte[])(recoveredValue85);
                           } else {
                              int recoveredValue86 = (recoveredValue54 - 1);
                              int recoveredValue87 = (recoveredValue86 - recoveredValue74);
                              byte recoveredValue88 = recoveredValue16[recoveredValue87];
                              joinrecoveredValue89: {
                        if (recoveredValue88 == recoveredValue45) {
                                 
                                 break joinrecoveredValue89;
                              } else {
                                 com.spire.presentation.packages.sprpzda recoveredValue91 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
                                 int recoveredValue92 = ((com.spire.presentation.packages.sprpzda)(recoveredValue91)).spr_u322C__u20DD__u222F_();
                                 this.spr_u25A5__u222C__uFEFF__u2014_((int)(recoveredValue92), (int)(-1), (int)(recoveredValue74));
                                 
                                 break joinrecoveredValue89;
                              }
                              }
                              int recoveredValue94 = recoveredValue74 + (-1);
                              int recoveredValue95 = (int)(recoveredValue94);
                              int recoveredValue96 = (int)(recoveredValue94);
                              recoveredValue74 = recoveredValue95;
                              recoveredValue75 = recoveredValue96;
                              continue looprecoveredValue76;
                           }
                        }
                     }
                  }
               } else {
                  joinrecoveredValue97: {
            if (recoveredValue45 == 0) {
                     com.spire.presentation.packages.sprpzda recoveredValue98 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
                     int recoveredValue99 = ((com.spire.presentation.packages.sprpzda)(recoveredValue98)).spr_u322C__u20DD__u222F_();
                     int recoveredValue100 = (recoveredValue45 & 255);
                     this.spr_u25A5__u222C__uFEFF__u2014_((int)(recoveredValue99), (int)(recoveredValue100), (int)(-1));
                     
                     break joinrecoveredValue97;
                  } else {
                     int recoveredValue102 = (recoveredValue45 & 255);
                     int recoveredValue103 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                     if (recoveredValue102 <= recoveredValue103) {
                        
                        break joinrecoveredValue97;
                     } else {
                        com.spire.presentation.packages.sprpzda recoveredValue105 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
                        int recoveredValue106 = ((com.spire.presentation.packages.sprpzda)(recoveredValue105)).spr_u322C__u20DD__u222F_();
                        int recoveredValue107 = (recoveredValue45 & 255);
                        this.spr_u25A5__u222C__uFEFF__u2014_((int)(recoveredValue106), (int)(recoveredValue107), (int)(-1));
                        
                        break joinrecoveredValue97;
                     }
                  }
                  }
                  int recoveredValue109 = (recoveredValue45 & 255);
                  int recoveredValue110 = (recoveredValue109 - 1);
                  int recoveredValue111 = recoveredValue110;
                  int recoveredValue112 = (int)(recoveredValue111);
                  int recoveredValue113 = (int)(recoveredValue110);
                  looprecoveredValue114: while (true) {
                     if (recoveredValue113 <= 0) {
                        int recoveredValue115 = (recoveredValue45 & 255);
                        int recoveredValue116 = (recoveredValue14 - recoveredValue115);
                        int recoveredValue117 = recoveredValue116;
                        if (!(recoveredValue116 <= 0)) {
                           byte[] recoveredValue118 = new byte[recoveredValue117];
                           byte[] recoveredValue119 = recoveredValue118;
                           com.spire.presentation.packages.sprvvja recoveredValue120 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue16));
                           com.spire.presentation.packages.sprvvja recoveredValue121 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue119));
                           com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue120), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue121), (int)(0), (int)(recoveredValue117));
                           int recoveredValue122 = recoveredValue16.length;
                           com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue16), (int)(0), (int)(recoveredValue122));
                           return (byte[])(recoveredValue119);
                        }
                        byte[] recoveredValue123 = new byte[0];
                        return (byte[])(recoveredValue123);
                     } else {
                        int recoveredValue124 = (recoveredValue14 - 1);
                        int recoveredValue125 = (recoveredValue124 - recoveredValue112);
                        byte recoveredValue126 = recoveredValue16[recoveredValue125];
                        joinrecoveredValue127: {
                  if (recoveredValue126 == recoveredValue45) {
                           
                           break joinrecoveredValue127;
                        } else {
                           com.spire.presentation.packages.sprpzda recoveredValue129 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
                           int recoveredValue130 = ((com.spire.presentation.packages.sprpzda)(recoveredValue129)).spr_u322C__u20DD__u222F_();
                           this.spr_u25A5__u222C__uFEFF__u2014_((int)(recoveredValue130), (int)(-1), (int)(recoveredValue112));
                           
                           break joinrecoveredValue127;
                        }
                        }
                        int recoveredValue132 = recoveredValue112 + (-1);
                        int recoveredValue133 = (int)(recoveredValue132);
                        int recoveredValue134 = (int)(recoveredValue132);
                        recoveredValue112 = recoveredValue133;
                        recoveredValue113 = recoveredValue134;
                        continue looprecoveredValue114;
                     }
                  }
               }
               }
               case 4: {
               joinrecoveredValue135: {
         if (recoveredValue45 == 0) {
                  com.spire.presentation.packages.sprpzda recoveredValue136 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
                  int recoveredValue137 = ((com.spire.presentation.packages.sprpzda)(recoveredValue136)).spr_u322C__u20DD__u222F_();
                  int recoveredValue138 = (recoveredValue45 & 255);
                  this.spr_u25A5__u222C__uFEFF__u2014_((int)(recoveredValue137), (int)(recoveredValue138), (int)(-1));
                  
                  break joinrecoveredValue135;
               } else {
                  int recoveredValue140 = (recoveredValue45 & 255);
                  int recoveredValue141 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                  if (recoveredValue140 <= recoveredValue141) {
                     
                     break joinrecoveredValue135;
                  } else {
                     com.spire.presentation.packages.sprpzda recoveredValue143 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
                     int recoveredValue144 = ((com.spire.presentation.packages.sprpzda)(recoveredValue143)).spr_u322C__u20DD__u222F_();
                     int recoveredValue145 = (recoveredValue45 & 255);
                     this.spr_u25A5__u222C__uFEFF__u2014_((int)(recoveredValue144), (int)(recoveredValue145), (int)(-1));
                     
                     break joinrecoveredValue135;
                  }
               }
               }
               int recoveredValue147 = (recoveredValue45 & 255);
               int recoveredValue148 = (recoveredValue147 - 1);
               int recoveredValue149 = recoveredValue148;
               int recoveredValue150 = (int)(recoveredValue149);
               int recoveredValue151 = (int)(recoveredValue148);
               looprecoveredValue152: while (true) {
                  if (recoveredValue151 <= 0) {
                     int recoveredValue153 = (recoveredValue45 & 255);
                     int recoveredValue154 = (recoveredValue14 - recoveredValue153);
                     int recoveredValue155 = recoveredValue154;
                     if (!(recoveredValue154 <= 0)) {
                        byte[] recoveredValue156 = new byte[recoveredValue155];
                        byte[] recoveredValue157 = recoveredValue156;
                        com.spire.presentation.packages.sprvvja recoveredValue158 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue16));
                        com.spire.presentation.packages.sprvvja recoveredValue159 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue157));
                        com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue158), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue159), (int)(0), (int)(recoveredValue155));
                        int recoveredValue160 = recoveredValue16.length;
                        com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue16), (int)(0), (int)(recoveredValue160));
                        return (byte[])(recoveredValue157);
                     }
                     byte[] recoveredValue161 = new byte[0];
                     return (byte[])(recoveredValue161);
                  } else {
                     int recoveredValue162 = (recoveredValue14 - 1);
                     int recoveredValue163 = (recoveredValue162 - recoveredValue150);
                     byte recoveredValue164 = recoveredValue16[recoveredValue163];
                     joinrecoveredValue165: {
               if (recoveredValue164 == 0) {
                        
                        break joinrecoveredValue165;
                     } else {
                        com.spire.presentation.packages.sprpzda recoveredValue167 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
                        int recoveredValue168 = ((com.spire.presentation.packages.sprpzda)(recoveredValue167)).spr_u322C__u20DD__u222F_();
                        this.spr_u25A5__u222C__uFEFF__u2014_((int)(recoveredValue168), (int)(-1), (int)(recoveredValue150));
                        
                        break joinrecoveredValue165;
                     }
                     }
                     int recoveredValue170 = recoveredValue150 + (-1);
                     int recoveredValue171 = (int)(recoveredValue170);
                     int recoveredValue172 = (int)(recoveredValue170);
                     recoveredValue150 = recoveredValue171;
                     recoveredValue151 = recoveredValue172;
                     continue looprecoveredValue152;
                  }
               }
               }
               case 5: {
               joinrecoveredValue173: {
         if (recoveredValue45 == 0) {
                  com.spire.presentation.packages.sprpzda recoveredValue174 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
                  int recoveredValue175 = ((com.spire.presentation.packages.sprpzda)(recoveredValue174)).spr_u322C__u20DD__u222F_();
                  int recoveredValue176 = (recoveredValue45 & 255);
                  this.spr_u25A5__u222C__uFEFF__u2014_((int)(recoveredValue175), (int)(recoveredValue176), (int)(-1));
                  
                  break joinrecoveredValue173;
               } else {
                  int recoveredValue178 = (recoveredValue45 & 255);
                  int recoveredValue179 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
                  if (recoveredValue178 <= recoveredValue179) {
                     
                     break joinrecoveredValue173;
                  } else {
                     com.spire.presentation.packages.sprpzda recoveredValue181 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u2022_;
                     int recoveredValue182 = ((com.spire.presentation.packages.sprpzda)(recoveredValue181)).spr_u322C__u20DD__u222F_();
                     int recoveredValue183 = (recoveredValue45 & 255);
                     this.spr_u25A5__u222C__uFEFF__u2014_((int)(recoveredValue182), (int)(recoveredValue183), (int)(-1));
                     
                     break joinrecoveredValue173;
                  }
               }
               }
               int recoveredValue185 = (recoveredValue45 & 255);
               int recoveredValue186 = (recoveredValue14 - recoveredValue185);
               int recoveredValue187 = recoveredValue186;
               if (!(recoveredValue186 <= 0)) {
                  byte[] recoveredValue188 = new byte[recoveredValue187];
                  byte[] recoveredValue189 = recoveredValue188;
                  com.spire.presentation.packages.sprvvja recoveredValue190 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue16));
                  com.spire.presentation.packages.sprvvja recoveredValue191 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue189));
                  com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue190), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue191), (int)(0), (int)(recoveredValue187));
                  int recoveredValue192 = recoveredValue16.length;
                  com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue16), (int)(0), (int)(recoveredValue192));
                  return (byte[])(recoveredValue189);
               }
               byte[] recoveredValue193 = new byte[0];
               return (byte[])(recoveredValue193);
               }
            }
         } else {
            int recoveredValue194 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
            int recoveredValue195 = this.spr_u2109__u215E_((byte[])(arg0), (int)(recoveredValue18), (int)(recoveredValue194), (byte[])(recoveredValue16), (int)(recoveredValue20));
            int recoveredValue196 = recoveredValue195;
            int recoveredValue197 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
            int recoveredValue198 = (recoveredValue18 + recoveredValue197);
            int recoveredValue199 = recoveredValue198;
            int recoveredValue200 = (recoveredValue20 + recoveredValue196);
            int recoveredValue201 = recoveredValue200;
            int recoveredValue202 = ((com.spire.presentation.packages.sprcwha)(this)).spr_u201C_;
            int recoveredValue203 = (recoveredValue19 - recoveredValue202);
            int recoveredValue204 = recoveredValue203;
            int recoveredValue205 = (int)(recoveredValue199);
            int recoveredValue206 = (int)(recoveredValue204);
            int recoveredValue207 = (int)(recoveredValue201);
            int recoveredValue208 = (int)(recoveredValue203);
            recoveredValue18 = recoveredValue205;
            recoveredValue19 = recoveredValue206;
            recoveredValue20 = recoveredValue207;
            recoveredValue21 = recoveredValue208;
            continue looprecoveredValue22;
         }
      }
   }

   private void spr_u25A5__u222C__uFEFF__u2014_(int arg0, int arg1, int arg2) {
      java.lang.String recoveredValue0 = "bLD\r[\u001d]\rPLDIICG\u0003";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprory.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprzxda.spr_u250D__u215E_((java.lang.String)(recoveredValue1));
      java.lang.Object[] recoveredValue3 = new java.lang.Object[1];
      java.lang.Integer recoveredValue4 = java.lang.Integer.valueOf((int)(arg0));
      ((java.lang.Object[])(recoveredValue3))[0] = recoveredValue4;
      java.lang.String recoveredValue5 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue2), (java.lang.Object[])(recoveredValue3));
      java.lang.String recoveredValue6 = recoveredValue5;
      if (arg1 < 0) {
         if (arg2 < 0) {
            com.spire.presentation.packages.sprlcia recoveredValue8 = new com.spire.presentation.packages.sprlcia((java.lang.String)(recoveredValue6));
            throw recoveredValue8;
         } else {
            java.lang.String recoveredValue9 = "\re_RBR\rFBUCD\rAY\u0000]O^IYIBN\r[\u001d]\u0003";
            java.lang.String recoveredValue10 = com.spire.presentation.packages.sprory.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
            java.lang.String recoveredValue11 = com.spire.presentation.packages.sprzxda.spr_u250D__u215E_((java.lang.String)(recoveredValue10));
            java.lang.Object[] recoveredValue12 = new java.lang.Object[1];
            java.lang.Integer recoveredValue13 = java.lang.Integer.valueOf((int)(arg2));
            ((java.lang.Object[])(recoveredValue12))[0] = recoveredValue13;
            java.lang.String recoveredValue14 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue11), (java.lang.Object[])(recoveredValue12));
            java.lang.String recoveredValue15 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue14));
            java.lang.String recoveredValue16 = recoveredValue15;
            com.spire.presentation.packages.sprlcia recoveredValue18 = new com.spire.presentation.packages.sprlcia((java.lang.String)(recoveredValue16));
            throw recoveredValue18;
         }
      } else {
         java.lang.String recoveredValue19 = "?qqN~Tv\\?TzVxLw\u0018d\bb\u0016";
         java.lang.String recoveredValue20 = com.spire.presentation.packages.sprhmaa.spr_u2156__u201C_((java.lang.String)(recoveredValue19));
         java.lang.String recoveredValue21 = com.spire.presentation.packages.sprzxda.spr_u250D__u215E_((java.lang.String)(recoveredValue20));
         java.lang.Object[] recoveredValue22 = new java.lang.Object[1];
         java.lang.Integer recoveredValue23 = java.lang.Integer.valueOf((int)(arg1));
         ((java.lang.Object[])(recoveredValue22))[0] = recoveredValue23;
         java.lang.String recoveredValue24 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue21), (java.lang.Object[])(recoveredValue22));
         java.lang.String recoveredValue25 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue24));
         java.lang.String recoveredValue26 = recoveredValue25;
         if (arg2 < 0) {
            com.spire.presentation.packages.sprlcia recoveredValue28 = new com.spire.presentation.packages.sprlcia((java.lang.String)(recoveredValue26));
            throw recoveredValue28;
         } else {
            java.lang.String recoveredValue29 = "\re_RBR\rFBUCD\rAY\u0000]O^IYIBN\r[\u001d]\u0003";
            java.lang.String recoveredValue30 = com.spire.presentation.packages.sprory.spr_u2156__u201C_((java.lang.String)(recoveredValue29));
            java.lang.String recoveredValue31 = com.spire.presentation.packages.sprzxda.spr_u250D__u215E_((java.lang.String)(recoveredValue30));
            java.lang.Object[] recoveredValue32 = new java.lang.Object[1];
            java.lang.Integer recoveredValue33 = java.lang.Integer.valueOf((int)(arg2));
            ((java.lang.Object[])(recoveredValue32))[0] = recoveredValue33;
            java.lang.String recoveredValue34 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue31), (java.lang.Object[])(recoveredValue32));
            java.lang.String recoveredValue35 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue26), (java.lang.String)(recoveredValue34));
            java.lang.String recoveredValue36 = recoveredValue35;
            com.spire.presentation.packages.sprlcia recoveredValue38 = new com.spire.presentation.packages.sprlcia((java.lang.String)(recoveredValue36));
            throw recoveredValue38;
         }
      }
   }
}
