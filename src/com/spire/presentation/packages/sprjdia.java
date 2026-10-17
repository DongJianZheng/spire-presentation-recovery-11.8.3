package com.spire.presentation.packages;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public class sprjdia extends sprhlia {
   private final int spr_u203C_;
   private final Field spr_u201D_;
   private int spr_u2031_;

   private int spr_u2447__u222D__uFEFF__u2014_() {
      int modifiers = this.spr_u201D_.getModifiers();
      int flags = 0;
      if (Modifier.isPublic(modifiers)) flags |= 6;
      if (Modifier.isPrivate(modifiers)) flags |= 1;
      if (Modifier.isProtected(modifiers)) flags |= 4;
      if (Modifier.isStatic(modifiers)) flags |= 16;
      return flags;
   }

   @Override
   public Object[] spr_u2540__u2018_/* $VF was: spr╀‘ */(sprvfia sprvfia, boolean i) {
      if (sprvfia == null) {
         throw new sprkyja(spryrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005V\u0010P\r@\u0011V\u0001v\u001dR\u0001"));
      } else {
         sprclia sprclia;
         if ((sprclia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprvfia.spr_u2557__u201C_/* $VF was: spr╗“ */(), sprclia.class)) == null) {
            throw new sprquha(
               sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("W~sb#jvtw'ab#f#szwf'sulqjcfc#ez'wof'qrmsjjf)"),
               spryrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005V\u0010P\r@\u0011V\u0001v\u001dR\u0001")
            );
         } else {
            return sprudia.spr_u233A__u2243__uFEFF__u2014_/* $VF was: spr⌺≃﻿— */(this, sprclia);
         }
      }
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_.getName();
   }

   @Override
   public Annotation[] spr_u258C__u233C_/* $VF was: spr▌⌼ */() {
      return this.spr_u201D_.getAnnotations();
   }

   @Override
   public sprvfia spr_u2440__u222E__uFEFF__u2014_/* $VF was: spr⑀∮﻿— */() {
      return null;
   }

   @Override
   public Field spr_u252D__u222E__uFEFF__u2014_/* $VF was: spr┭∮﻿— */() {
      return this.spr_u201D_;
   }

   public sprjdia(Field field, int i) {
      this.spr_u201D_ = field;
      this.spr_u203C_ = i;
      this.spr_u2031_ = this.spr_u2447__u222D__uFEFF__u2014_/* $VF was: spr⑇∭﻿— */();
   }

   public int spr_u2520__u222D__uFEFF__u2014_/* $VF was: spr┠∭﻿— */() {
      return this.spr_u203C_;
   }

   @Override
   public sprvfia spr_u222D__u250C_/* $VF was: spr∭┌ */() {
      return spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(this.spr_u201D_.getType());
   }

   @Override
   public boolean spr_u253A__u2018_/* $VF was: spr┺‘ */(sprvfia sprvfia, boolean i) {
      if (sprvfia == null) {
         throw new sprkyja(sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("fwsqnarwbW~sb"));
      } else {
         sprclia sprclia;
         if ((sprclia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprvfia.spr_u2557__u201C_/* $VF was: spr╗“ */(), sprclia.class)) == null) {
            throw new sprquha(
               spryrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("%P\u0003W\tG\nVDO\u0011Q\u0010\u0002\u0006GDCDv\u001dR\u0001"),
               sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("fwsqnarwbW~sb")
            );
         } else {
            return sprudia.spr_u2511__u2242__uFEFF__u2014_/* $VF was: spr┑≂﻿— */(this, sprclia);
         }
      }
   }

   @Override
   public Object spr_u2511__u2521_/* $VF was: spr┑┡ */(Object object) {
      if (!this.spr_u2588__u222D__uFEFF__u2014_/* $VF was: spr█∭﻿— */() && object == null) {
         throw new sprnfia(
            spryrb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "0J\u0001\u0002\u0002K\u0001N\u0000\u0002\rQDL\u000bLIQ\u0010C\u0010K\u0007\u0002\u0005L\u0000\u0002\u000b@\u000e\u0002\rQDL\u0011N\b"
            )
         );
      }

      try {
         return this.spr_u201D_.get(object);
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new sprquha(sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wof'nbwolc#np'mbjskbq'gb`kbufc#ilu#nmofujsfc#ez'wof'`kbtp'la#ham"));
      } catch (IllegalAccessException illegalaccessexception) {
         throw new sprycja(
            spryrb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "v\fGDA\u0005N\bG\u0016\u0002\u0000M\u0001QDL\u000bVDJ\u0005T\u0001\u0002\u0014G\u0016O\rQ\u0017K\u000bLDV\u000b\u0002\u0005A\u0007G\u0017QDV\fK\u0017\u0002\u0002K\u0001N\u0000"
            )
         );
      }
   }

   @Override
   public void spr_u2592__u222D__uFEFF__u2014_/* $VF was: spr▒∭﻿— */(Object object, Object object1, int i, sprqjia sprqjia, sprvfja sprvfja) {
      try {
         this.spr_u201D_.set(object, object1);
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new sprquha("");
      } catch (IllegalAccessException illegalaccessexception) {
         throw new sprycja(sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wof'`fokfu#clbp'mhw'kfub#wfunnptjhm'wh#f`dftp'wojt#ajboc"));
      }
   }

   @Override
   public Object[] spr_u2449__u2018_/* $VF was: spr⑉‘ */(boolean i) {
      return sprudia.spr_u233A__u2243__uFEFF__u2014_/* $VF was: spr⌺≃﻿— */(this, spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(Object.class));
   }

   @Override
   public sprvfia spr_u257B__uFE3C__uFEFF__u2014_/* $VF was: spr╻︼﻿— */() {
      return spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(this.spr_u201D_.getDeclaringClass());
   }

   @Override
   public sprthia spr_u25A9__u222D__uFEFF__u2014_/* $VF was: spr▩∭﻿— */() {
      return null;
   }

   @Override
   public int spr_u2042_/* $VF was: spr⁂ */() {
      return this.spr_u2031_;
   }
}
