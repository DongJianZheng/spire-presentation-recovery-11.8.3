package com.spire.presentation.packages;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;

public final class sprnbq {
   private final Field spr_u2031_;

   public boolean spr_u2535__u2531_/* $VF was: spr┵┱ */() {
      return this.spr_u2031_.isSynthetic();
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_.getName();
   }

   public Type spr_u253E__u2530_/* $VF was: spr┾┰ */() {
      return this.spr_u2031_.getGenericType();
   }

   public Collection<Annotation> spr_u258C__u233C_/* $VF was: spr▌⌼ */() {
      return Arrays.asList(this.spr_u2031_.getAnnotations());
   }

   public sprnbq(Field field) {
      sprthq.spr_u2527__u2531_/* $VF was: spr┧┱ */(field);
      this.spr_u2031_ = field;
   }

   public boolean spr_u258E__u2531_/* $VF was: spr▎┱ */(int i) {
      return (this.spr_u2031_.getModifiers() & i) != 0;
   }

   public <T extends Annotation> T spr_u2541__u2530_/* $VF was: spr╁┰ */(Class<T> oclass) {
      return this.spr_u2031_.getAnnotation(oclass);
   }

   public Class<?> spr_u2515__u2531_/* $VF was: spr┕┱ */() {
      return this.spr_u2031_.getType();
   }

   public Object spr_u2580__u2521_/* $VF was: spr▀┡ */(Object object) throws IllegalAccessException {
      return this.spr_u2031_.get(object);
   }

   public Class<?> spr_u2554__u2531_/* $VF was: spr╔┱ */() {
      return this.spr_u2031_.getDeclaringClass();
   }
}
