package com.spire.presentation.packages;

import javax.imageio.metadata.IIOInvalidTreeException;
import javax.imageio.metadata.IIOMetadata;
import org.w3c.dom.Node;

public class sprljea extends IIOMetadata {
   private sprpzea spr_u2031_;

   @Override
   public boolean isReadOnly() {
      return true;
   }

   @Override
   public Node getAsTree(String s) {
      return null;
   }

   @Override
   public void mergeTree(String s, Node node) throws IIOInvalidTreeException {
   }

   public sprljea(sprpzea sprpzea) {
      this.spr_u2031_ = sprpzea;
   }

   public sprpzea spr_u257A__u00AC__uFEFF__u2014_/* $VF was: spr╺¬﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public void reset() {
   }
}
