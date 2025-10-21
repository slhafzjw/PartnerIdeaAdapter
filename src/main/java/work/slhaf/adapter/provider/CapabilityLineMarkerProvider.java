package work.slhaf.adapter.provider;

import com.intellij.codeInsight.daemon.RelatedItemLineMarkerInfo;
import com.intellij.codeInsight.daemon.RelatedItemLineMarkerProvider;
import com.intellij.codeInsight.navigation.NavigationGutterIconBuilder;
import com.intellij.psi.PsiAnnotation;
import com.intellij.psi.PsiClass;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiMethod;
import org.jetbrains.annotations.NotNull;
import work.slhaf.adapter.common.util.AnnotationFinder;

import javax.swing.*;
import java.util.Collection;

import static work.slhaf.adapter.common.Constant.Capability.*;
import static work.slhaf.adapter.common.Constant.Common.CAPABILITY_TO_IMPLEMENT;
import static work.slhaf.adapter.common.Constant.Common.LACK_IMPLEMENT_METHOD;
import static work.slhaf.adapter.common.util.ElementUtil.Method.getMethodSignature;
import static work.slhaf.adapter.common.util.ElementUtil.Method.getMethodToolTipText;

/**
 * 从 Capability 方法跳转至 Capability 或者 CoordinateManager 方法
 */
public class CapabilityLineMarkerProvider extends PartnerLineMarkerProvider {

    @Override
    protected @NotNull Icon getIcon(PsiMethod targetMethod) {
        return targetMethod == null ? LACK_IMPLEMENT_METHOD : CAPABILITY_TO_IMPLEMENT;
    }

    @Override
    protected PsiMethod findTargetMethod(PsiMethod method) {
        //查找对应capabilityCore中同签名的方法、coordinateManager中同签名且属性一致的方法
        String thisSignature = getMethodSignature(method);
        String wantedValue = method.getContainingClass().getAnnotation(CAPABILITY_ANNOTATION).findAttributeValue(CAPABILITY_VALUE).getText();

        if (isCoordinateAnnotated(method)) {
            Collection<PsiClass> classes = AnnotationFinder.findAnnotatedClassesWithValue(method.getProject(), COORDINATE_MANAGER_ANNOTATION, null);
            for (PsiClass psiClass : classes) {
                for (PsiMethod psiMethod : psiClass.getMethods()) {
                    PsiAnnotation annotation = psiMethod.getAnnotation(COORDINATED_ANNOTATION);
                    if (annotation == null) {
                        continue;
                    }
                    if (isTargetCoordinateValue(annotation, wantedValue) && thisSignature.equals(getMethodSignature(psiMethod))) {
                        return psiMethod;
                    }
                }
            }
        } else {
            Collection<PsiClass> classes = AnnotationFinder.findAnnotatedClassesWithValue(method.getProject(), CAPABILITY_CORE_ANNOTATION, wantedValue);
            for (PsiClass psiClass : classes) {
                for (PsiMethod psiMethod : psiClass.getMethods()) {
                    if (psiMethod.getAnnotation(CAPABILITY_METHOD_ANNOTATION) == null) {
                        continue;
                    }
                    String methodSignature = getMethodSignature(psiMethod);
                    if (thisSignature.equals(methodSignature)) return psiMethod;
                }
            }
        }
        return null;
    }

    @Override
    protected boolean shouldShowIcon(PsiMethod method) {
        return true;
    }

    @Override
    protected boolean insideTargetLocation(PsiMethod method) {
        PsiAnnotation annotation = method.getContainingClass().getAnnotation(CAPABILITY_ANNOTATION);
        return annotation != null;
    }

    private boolean isTargetCoordinateValue(PsiAnnotation annotation, String wantedValue) {
        String text = annotation.findAttributeValue(COORDINATED_VALUE).getText();
        return text.equals(wantedValue);
    }

    private boolean isCoordinateAnnotated(PsiMethod method) {
        PsiAnnotation annotation = method.getAnnotation(TO_COORDINATE_ANNOTATION);
        return annotation != null;
    }

}
