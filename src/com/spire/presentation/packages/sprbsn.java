package com.spire.presentation.packages;

@sprtea
public abstract class sprbsn<T> implements sprdz, Cloneable {
   private sprvrx spr_u2031_;

   public void spr_u2513__u2506_/* $VF was: spr┓┆ */(int i, T object, T object1) {
   }

   public void spr_u2031__u2506_/* $VF was: spr‱┆ */(int i, T object) {
   }

   @sprtea
   public sprvrx spr_u2546__u2506_/* $VF was: spr╆┆ */() {
      return this.spr_u2031_;
   }

   public void spr_uFE3B__u2507_/* $VF was: spr︻┇ */(int i, Object object) {
   }

   public sprbsn() {
      this.spr_u2031_ = new sprvrx();
   }

   public void spr_u257B__u2506_/* $VF was: spr╻┆ */(int i, T object) {
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   @Override
   public void clear() {
      this.spr_u250B__u2506_/* $VF was: spr┋┆ */();
      this.spr_u2031_.clear();
      this.spr_u2591__u2506_/* $VF was: spr░┆ */();
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public boolean spr_u253F__u00A9_/* $VF was: spr┿© */(T object) {
      int i = this.spr_u2328__u2506_/* $VF was: spr⌨┆ */((T)object);
      boolean flag = false;
      if (i >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
         flag = true;
      }

      return flag;
   }

   @sprtea
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprbsn sprbsn = (sprbsn)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
      sprbsn.spr_u2031_ = new sprvrx(this.spr_u2593__u00AC_/* $VF was: spr▓¬ */());
      return sprbsn;
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      this.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(i);
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   public int spr_u2328__u2506_/* $VF was: spr⌨┆ */(T object) {
      return this.spr_u2031_.indexOf(object);
   }

   public void spr_u2103__u2506_/* $VF was: spr℃┆ */(int i, T object) {
      this.spr_uFE3B__u2507_/* $VF was: spr︻┇ */(i, object);
      this.spr_u2031_.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, object);
      this.spr_u251E__u2506_/* $VF was: spr┞┆ */(i, object);
   }

   public void spr_u250B__u2506_/* $VF was: spr┋┆ */() {
   }

   public void spr_u251E__u2506_/* $VF was: spr┞┆ */(int i, Object object) {
   }

   public T spr_u2534_/* $VF was: spr┴ */(int i) {
      return (T)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   @Override
   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      Object object = this.spr_u2534_/* $VF was: spr┴ */(i);
      this.spr_u257B__u2506_/* $VF was: spr╻┆ */(i, (T)object);
      this.spr_u2031_.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
      this.spr_u2031__u2506_/* $VF was: spr‱┆ */(i, (T)object);
   }

   public sprdz spr_u232D__u2506_/* $VF was: spr⌭┆ */() {
      return this.spr_u2031_;
   }

   public void spr_u2242__u2507_/* $VF was: spr≂┇ */(int i, T object, T object1) {
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */();
   }

   public void spr_u222F__u2506_/* $VF was: spr∯┆ */(int i, T object) {
      Object object1 = this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
      this.spr_u2513__u2506_/* $VF was: spr┓┆ */(i, (T)object1, (T)object);
      this.spr_u2031_.spr_u2500__u00AC_/* $VF was: spr─¬ */(i, object);
      this.spr_u2242__u2507_/* $VF was: spr≂┇ */(i, (T)object1, (T)object);
   }

   public boolean spr_u2444__u00A9_/* $VF was: spr⑄© */(T object) {
      return this.spr_u2031_.contains(object);
   }

   public void spr_u215C__u2505_/* $VF was: spr⅜┅ */(T[] aobject, int i) {
      this.spr_u2031_.spr_u244A__u251E_/* $VF was: spr⑊┞ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), i);
   }

   public sprbsn(int i) {
      this.spr_u2031_ = new sprvrx(i);
   }

   @Override
   public void spr_u3028__u00AC_/* $VF was: spr〨¬ */(Object object) {
      int i;
      this.spr_uFE3B__u2507_/* $VF was: spr︻┇ */(i = this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(), object);
      this.spr_u2031_.add(object);
      this.spr_u251E__u2506_/* $VF was: spr┞┆ */(i, object);
   }

   @Override
   public sprmba spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return this.spr_u2031_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public void spr_u2591__u2506_/* $VF was: spr░┆ */() {
   }

   @Override
   public sprmba iterator() {
      return this.spr_u222D__u00AC_();
   }

   public com.spire.presentation.packages.sprtca recoveryBridge$0c5be8d1fb2b() {
      com.spire.presentation.packages.sprmba recoveredValue0 = ((com.spire.presentation.packages.sprbsn)(this)).spr_u222D__u00AC_();
      return (com.spire.presentation.packages.sprtca)(recoveredValue0);
   }


   public java.util.Iterator recoveryBridge$c05f04ef118d() {
      com.spire.presentation.packages.sprmba recoveredValue0 = ((com.spire.presentation.packages.sprbsn)(this)).spr_u222D__u00AC_();
      return (java.util.Iterator)(recoveredValue0);
   }

}
