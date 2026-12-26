package org.fourthline.cling.binding.xml;

import org.fourthline.cling.model.meta.Service;
import org.w3c.dom.Document;

/* JADX INFO: loaded from: classes2.dex */
public interface ServiceDescriptorBinder {
    Document buildDOM(Service service) throws DescriptorBindingException;

    <T extends Service> T describe(T t, String str) throws org.fourthline.cling.model.ValidationException, DescriptorBindingException;

    <T extends Service> T describe(T t, Document document) throws org.fourthline.cling.model.ValidationException, DescriptorBindingException;

    String generate(Service service) throws DescriptorBindingException;
}
