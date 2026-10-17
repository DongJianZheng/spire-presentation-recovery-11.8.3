package com.spire.presentation.diagrams;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.packages.sprecr;
import com.spire.presentation.packages.sprftaa;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprpvaa;
import java.lang.reflect.InvocationTargetException;

public interface ISmartArtNodeCollection extends sproq {
   Object getSyncRoot();

   ISmartArtNode get(int i);

   boolean isSynchronized();

   void copyTo(Object[] aobject, int i);

   void removeNode(ISmartArtNode ismartartnode) throws IllegalAccessException, sprpvaa, DocumentEditException, InstantiationException, InvocationTargetException, sprecr;

   void removeNode(int i) throws sprftaa, InvocationTargetException, DocumentEditException, sprecr, InstantiationException, IllegalAccessException;

   int getCount();

   ISmartArtNode addNode() throws IllegalAccessException, InvocationTargetException, InstantiationException, sprpvaa, DocumentEditException, sprecr;

   boolean removeNodeByPosition(int i) throws IllegalAccessException, sprpvaa, DocumentEditException, InstantiationException, InvocationTargetException, sprecr;

   ISmartArtNode addNodeByPosition(int i) throws IllegalAccessException, InstantiationException, InvocationTargetException, sprecr, sprpvaa, DocumentEditException;

   ISmartArtNode getNodeByPosition(int i);
}
