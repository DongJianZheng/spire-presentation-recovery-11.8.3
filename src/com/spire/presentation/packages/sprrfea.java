package com.spire.presentation.packages;

import javax.imageio.metadata.IIOInvalidTreeException;
import javax.imageio.metadata.IIOMetadata;
import org.w3c.dom.Node;

public class sprrfea extends IIOMetadata {
   private sprmefa spr_u2026_;
   private sprrbfa spr_u203C_;
   private sprjgfa spr_u201D_;
   private int spr_u2031_ = -1;

   @Override
   public void mergeTree(String s, Node node) throws IIOInvalidTreeException {
   }

   @Override
   public Node getAsTree(String s) {
      return null;
   }

   public sprrbfa spr_u2530__u2122_/* $VF was: spr┰™ */() {
      return this.spr_u203C_;
   }

   public int spr_u06E9__u00A9__uFEFF__u2014_/* $VF was: spr۩©﻿— */() {
      return this.spr_u2031_;
   }

   public sprmefa spr_u2446__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⑆﻿—﻿— */() {
      return this.spr_u2026_;
   }

   @Override
   public void reset() {
   }

   public sprjgfa spr_u2501__u00AC__uFEFF__u2014_/* $VF was: spr━¬﻿— */() {
      return this.spr_u201D_;
   }

   public sprrfea(Integer integer, sprmefa sprmefa, sprrbfa sprrbfa, sprjgfa sprjgfa) {
      this.spr_u2026_ = null;
      this.spr_u203C_ = null;
      this.spr_u2031_ = integer != null ? integer : -1;
      this.spr_u2026_ = sprmefa;
      this.spr_u203C_ = sprrbfa;
      this.spr_u201D_ = sprjgfa;
   }

   @Override
   public boolean isReadOnly() {
      return true;
   }

   public sprrfea() {
      this.spr_u2026_ = null;
      this.spr_u203C_ = null;
   }
}
