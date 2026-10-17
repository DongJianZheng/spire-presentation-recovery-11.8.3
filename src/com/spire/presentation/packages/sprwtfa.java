package com.spire.presentation.packages;

import java.awt.Rectangle;

public final class sprwtfa {
   public boolean spr_u2026_ = false;
   public boolean spr_u203C_ = false;
   public short spr_u201D_;
   public Rectangle spr_u2031_;

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return 22;
   }

   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      short short1 = 0;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, -1698247209);
      int k = short1 ^ 22289;
      i += 4;
      short1 = (short)k;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)0);
      i += 2;
      short short2 = (short)this.spr_u2031_.x;
      short short3 = (short)this.spr_u2031_.y;
      short short4 = (short)(this.spr_u2031_.x + this.spr_u2031_.width);
      short short5 = (short)(this.spr_u2031_.y + this.spr_u2031_.height);
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, short2);
      i += 2;
      short1 = (short)(short1 ^ short2);
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, short3);
      i += 2;
      short1 = (short)(short1 ^ short3);
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, short4);
      i += 2;
      short1 = (short)(short1 ^ short4);
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, short5);
      i += 2;
      short1 = (short)(short1 ^ short5);
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u201D_);
      i += 2;
      short1 = (short)(short1 ^ this.spr_u201D_);
      int j = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, 0);
      i = j + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, short1);
      return i;
   }

   public int spr_u2542__u2020__uFEFF__u2014_/* $VF was: spr╂†﻿— */(byte[] abyte, int i) throws sprrofa {
      if (sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i) != -1698247209) {
         throw new sprrofa(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("s|DaD.DkWj_`Q.aCp^ZoUkWlZk~kWjS|"));
      }

      int k = i + 2;
      short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      short short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k);
      i = k + 2;
      short1 = (short)(short1 ^ short3);
      short short2 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i += 2;
      short1 = (short)(short1 ^ short2);
      this.spr_u2031_ = sprjsfa.spr_u322C__u20DD__u2021__uFEFF__u2014_/* $VF was: spr㈬⃝‡﻿— */(abyte, i);
      short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i += 2;
      short1 = (short)(short1 ^ short3);
      short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i += 2;
      short1 = (short)(short1 ^ short3);
      short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i += 2;
      short1 = (short)(short1 ^ short3);
      short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i += 2;
      short1 = (short)(short1 ^ short3);
      if (this.spr_u2031_.width < 0) {
         this.spr_u2031_.x = this.spr_u2031_.x + this.spr_u2031_.width;
         this.spr_u2031_.width = -this.spr_u2031_.width;
         this.spr_u2026_ = true;
      }

      if (this.spr_u2031_.height < 0) {
         this.spr_u2031_.y = this.spr_u2031_.y + this.spr_u2031_.height;
         this.spr_u2031_.height = -this.spr_u2031_.height;
         this.spr_u203C_ = true;
      }

      this.spr_u201D_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i += 2;
      short1 = (short)(short1 ^ this.spr_u201D_);
      if (this.spr_u201D_ < 1) {
         this.spr_u201D_ = 1440;
      }

      int j = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      short short4 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i += 2;
      short1 = (short)(short1 ^ short4);
      short4 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i += 2;
      short1 = (short)(short1 ^ short4);
      if ((short)(short1 ^ sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i)) != 0) {
         throw new sprrofa(sprxll.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\"&?&p&554=>3p\u0003\u001d\u0012\u000081755285\u001c5541\""));
      }

      short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      return 22;
   }
}
