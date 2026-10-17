package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public class sprtlj implements sprof {
   private Hashtable spr_u201D_;
   private Vector spr_u2031_;

   public void spr_u2031__u2030_/* $VF was: spr‱‰ */(ObjectInputStream objectinputstream) throws IOException, ClassNotFoundException {
      Object object;
      if ((object = objectinputstream.readObject()) instanceof Hashtable) {
         this.spr_u201D_ = (Hashtable)object;
         this.spr_u2031_ = (Vector)objectinputstream.readObject();
      } else {
         sprrzm sprrzmx;
         sprrzm sprrzmx__local22_17 = sprrzmx = new sprrzm((byte[])object);

         sprlem sprlem;
         while ((sprlem = (sprlem)sprrzmx__local22_17.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) != null) {
            sprrzmx__local22_17 = sprrzmx__local22_17;
            this.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprrzmx__local22_17.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */());
         }
      }
   }

   public sprtlj() {
      this(new Hashtable(), new Vector());
   }

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      if (this.spr_u201D_.containsKey(sprlem)) {
         this.spr_u201D_.put(sprlem, sprco);
      } else {
         this.spr_u201D_.put(sprlem, sprco);
         this.spr_u2031_.addElement(sprlem);
      }
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u2031_.elements();
   }

   public Vector spr_u21C6__u2022_/* $VF was: spr⇆• */() {
      return this.spr_u2031_;
   }

   public Hashtable spr_u2042_/* $VF was: spr⁂ */() {
      return this.spr_u201D_;
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
   }

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return (sprco)this.spr_u201D_.get(sprlem);
   }

   public sprtlj(Hashtable hashtable, Vector vector) {
      this.spr_u201D_ = hashtable;
      this.spr_u2031_ = vector;
   }

   public void spr_u2579__u2030_/* $VF was: spr╹‰ */(ObjectOutputStream objectoutputstream) throws IOException {
      if (this.spr_u2031_.size() == 0) {
         objectoutputstream.writeObject(new Hashtable());
         objectoutputstream.writeObject(new Vector());
      } else {
         ByteArrayOutputStream bytearrayoutputstream;
         sproen sproen = com.spire.presentation.packages.sproen.spr_u25D0__u2501_/* $VF was: spr◐━ */(bytearrayoutputstream = new ByteArrayOutputStream());

         Enumeration enumeration;
         for (Enumeration enumeration1 = enumeration = this.spr_u2109_/* $VF was: spr℉ */(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
            sprlem sprlem = com.spire.presentation.packages.sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement());
            sproen.spr_u2339__u2502_/* $VF was: spr⌹│ */(sprlem);
            sproen.spr_u2156__u2501_/* $VF was: spr⅖━ */((sprco)this.spr_u201D_.get(sprlem));
         }

         objectoutputstream.writeObject(bytearrayoutputstream.toByteArray());
      }
   }
}
