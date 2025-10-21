package work.slhaf.adapter.provider;

import com.intellij.codeInsight.daemon.RelatedItemLineMarkerInfo;
import com.intellij.codeInsight.daemon.RelatedItemLineMarkerProvider;
import com.intellij.psi.PsiAnnotation;
import com.intellij.psi.PsiClass;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiMethod;
import org.jetbrains.annotations.NotNull;
import work.slhaf.adapter.common.util.AnnotationFinder;

import javax.swing.*;
import java.util.Collection;

import static work.slhaf.adapter.common.Constant.Capability.*;
import static work.slhaf.adapter.common.Constant.Common.*;
import static work.slhaf.adapter.common.util.ElementUtil.Method.getMethodSignature;

public class CoordinateLineMarkerProvider extends PartnerLineMarkerProvider {

    @Override
    protected @NotNull Icon getIcon(PsiMethod targetMethod) {
        return targetMethod == null ? LACK_CAPABILITY_METHOD : IMPLEMENT_TO_CAPABILITY;
    }

    @Override
    protected PsiMethod findTargetMethod(PsiMethod method) {
        String thisSignature = getMethodSignature(method);
        String wantedValue = method.getAnnotation(COORDINATED_ANNOTATION).findAttributeValue(COORDINATED_VALUE).getText();
        Collection<PsiClass> classes = AnnotationFinder.findAnnotatedClassesWithValue(method.getProject(), CAPABILITY_ANNOTATION, wantedValue);
        for (PsiClass psiClass : classes) {
            for (PsiMethod psiMethod : psiClass.getMethods()) {
                if (thisSignature.equals(getMethodSignature(psiMethod)) && psiMethod.getAnnotation(TO_COORDINATE_ANNOTATION) != null) {
                    return psiMethod;
                }
            }
        }
        return null;
    }

    @Override
    protected boolean shouldShowIcon(PsiMethod method) {
        PsiAnnotation annotation = method.getAnnotation(COORDINATED_ANNOTATION);
        return annotation != null;
    }

    @Override
    protected boolean insideTargetLocation(PsiMethod method) {
        PsiAnnotation annotation = method.getContainingClass().getAnnotation(COORDINATE_MANAGER_ANNOTATION);
        return annotation != null;
    }
}
