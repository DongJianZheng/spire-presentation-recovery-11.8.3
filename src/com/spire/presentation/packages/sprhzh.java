package com.spire.presentation.packages;

import java.security.PrivateKey;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class sprhzh implements PrivateKey {
   private final Map<String, Object> spr_u203C_;
   private final PrivateKey spr_u201D_;
   public static final String spr_u2031_ = "label";

   @Override
   public String toString() {
      return this.spr_u203C_.containsKey("label") ? this.spr_u203C_.get("label").toString() : this.spr_u201D_.toString();
   }

   @Override
   public byte[] getEncoded() {
      return this.spr_u201D_.getEncoded();
   }

   public PrivateKey spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u201D_;
   }

   public Object spr_u2156__u233C_/* $VF was: spr⅖⌼ */(String s) {
      return this.spr_u203C_.get(s);
   }

   public sprhzh(PrivateKey privatekey, Map<String, Object> map) {
      this.spr_u201D_ = privatekey;
      this.spr_u203C_ = map;
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_.hashCode();
   }

   public sprhzh spr_u25A6__u233C_/* $VF was: spr▦⌼ */(String s) {
      HashMap hashmap;
      (hashmap = new HashMap<>(this.spr_u203C_)).remove(s);
      return new sprhzh(this.spr_u201D_, Collections.unmodifiableMap(hashmap));
   }

   public sprhzh(PrivateKey privatekey, String s) {
      this.spr_u201D_ = privatekey;
      this.spr_u203C_ = Collections.singletonMap("label", s);
   }

   @Override
   public boolean equals(Object object) {
      return object instanceof sprhzh ? this.spr_u201D_.equals(((sprhzh)object).spr_u201D_) : this.spr_u201D_.equals(object);
   }

   public Map<String, Object> spr_u258C__u233C_/* $VF was: spr▌⌼ */() {
      return this.spr_u203C_;
   }

   @Override
   public String getFormat() {
      return this.spr_u201D_.getFormat();
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u201D_.getAlgorithm();
   }

   public sprhzh spr_u2247__u233E_/* $VF was: spr≇⌾ */(String s, Object object) {
      HashMap hashmap;
      (hashmap = new HashMap<>(this.spr_u203C_)).put(s, object);
      return new sprhzh(this.spr_u201D_, Collections.unmodifiableMap(hashmap));
   }
}
