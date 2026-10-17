package com.spire.presentation.packages;

@sprrsa
public abstract class sprisq implements sprvz, sprww, sproq {
   public sprwvn spr_u2031_;

   @Override
   public Object spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   @Override
   public boolean spr_u233E__u00A9_/* $VF was: spr⌾© */() {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u233E__u00A9_/* $VF was: spr⌾© */();
   }

   @Override
   public int spr_u3028__u00AC_/* $VF was: spr〨¬ */(Object object) {
      this.spr_u2595__u2530_/* $VF was: spr▕┰ */(object);
      int i;
      this.spr_uFE3B__u2507_/* $VF was: spr︻┇ */(i = this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size(), object);
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);

      try {
         this.spr_u251E__u2506_/* $VF was: spr┞┆ */(i, object);
         return i;
      } catch (RuntimeException runtimeexception) {
         this.spr_u2546__u2506_/* $VF was: spr╆┆ */().removeAt(i);
         throw runtimeexception;
      }
   }

   @Override
   public void clear() {
      this.spr_u250B__u2506_/* $VF was: spr┋┆ */();
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().clear();
      this.spr_u2591__u2506_/* $VF was: spr░┆ */();
   }

   @Override
   public boolean contains(Object object) {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().contains(object);
   }

   public void spr_u251E__u2506_/* $VF was: spr┞┆ */(int i, Object object) {
   }

   @Override
   public void removeAt(int i) {
      Object object;
      this.spr_u2595__u2530_/* $VF was: spr▕┰ */(object = this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i));
      this.spr_u257B__u2506_/* $VF was: spr╻┆ */(i, object);
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().removeAt(i);
      this.spr_u2031__u2506_/* $VF was: spr‱┆ */(i, object);
   }

   @Override
   public void spr_u2500__u00AC_/* $VF was: spr─¬ */(int i, Object object) {
      if (i >= 0 && i < this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size()) {
         this.spr_u2595__u2530_/* $VF was: spr▕┰ */(object);
         Object object1 = this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
         this.spr_u2513__u2506_/* $VF was: spr┓┆ */(i, object1, object);
         this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u2500__u00AC_/* $VF was: spr─¬ */(i, object);

         try {
            this.spr_u2242__u2507_/* $VF was: spr≂┇ */(i, object1, object);
         } catch (RuntimeException runtimeexception) {
            this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u2500__u00AC_/* $VF was: spr─¬ */(i, object1);
            throw runtimeexception;
         }
      } else {
         throw new sprawja("index");
      }
   }

   public sprwvn spr_u2546__u2506_/* $VF was: spr╆┆ */() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new sprwvn();
      }

      return this.spr_u2031_;
   }

   public void spr_u2031__u2506_/* $VF was: spr‱┆ */(int i, Object object) {
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().copyTo(sprvvja, i);
   }

   public void setCapacity(int i) {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new sprwvn();
      }

      this.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(i);
   }

   public void spr_u2513__u2506_/* $VF was: spr┓┆ */(int i, Object object, Object object1) {
   }

   @Override
   public boolean isSynchronized() {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().isSynchronized();
   }

   public sprvz spr_u232D__u2506_/* $VF was: spr⌭┆ */() {
      return this;
   }

   @Override
   public int size() {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size();
   }

   public void spr_u2242__u2507_/* $VF was: spr≂┇ */(int i, Object object, Object object1) {
   }

   @Override
   public int indexOf(Object object) {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().indexOf(object);
   }

   public void spr_u2595__u2530_/* $VF was: spr▕┰ */(Object object) {
      if (null == object) {
         throw new sprkyja(sproxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("VYyZpUa_zXWWfS;y{`tZ|RtBp\f5\u007f{@tZ|R5FtDt[pBpD5@tZ`S5FtEfSq\u0016aY5[pB}Yq\f5X`Zy"));
      }
   }

   public void spr_uFE3B__u2507_/* $VF was: spr︻┇ */(int i, Object object) {
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().iterator();
   }

   public sprisq(int i) {
      this.spr_u2031_ = new sprwvn(i);
   }

   @Override
   public void spr_u2527__u00AC_/* $VF was: spr┧¬ */(Object object) {
      this.spr_u2595__u2530_/* $VF was: spr▕┰ */(object);
      int i;
      if ((i = this.spr_u2546__u2506_/* $VF was: spr╆┆ */().indexOf(object)) == -1) {
         throw new sprquha(sprqlfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("`wQ?QsQrQq@?W~Zq[k\u0014}Q?RpAqP1"), "value");
      }

      this.spr_u257B__u2506_/* $VF was: spr╻┆ */(i, object);
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u2527__u00AC_/* $VF was: spr┧¬ */(object);
      this.spr_u2031__u2506_/* $VF was: spr‱┆ */(i, object);
   }

   @Override
   public Object getSyncRoot() {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().getSyncRoot();
   }

   public void spr_u2591__u2506_/* $VF was: spr░┆ */() {
   }

   public void spr_u250B__u2506_/* $VF was: spr┋┆ */() {
   }

   @Override
   public void spr_u2328__u00A9_/* $VF was: spr⌨© */(int i, Object object) {
      this.spr_u2595__u2530_/* $VF was: spr▕┰ */(object);
      this.spr_uFE3B__u2507_/* $VF was: spr︻┇ */(i, object);
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u2328__u00A9_/* $VF was: spr⌨© */(i, object);

      try {
         this.spr_u251E__u2506_/* $VF was: spr┞┆ */(i, object);
      } catch (RuntimeException runtimeexception) {
         this.spr_u2546__u2506_/* $VF was: spr╆┆ */().removeAt(i);
         throw runtimeexception;
      }
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u232B__u00A9_/* $VF was: spr⌫© */();
   }

   public sprisq() {
   }

   public int getCapacity() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new sprwvn();
      }

      return this.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */();
   }

   public void spr_u257B__u2506_/* $VF was: spr╻┆ */(int i, Object object) {
   }
}
