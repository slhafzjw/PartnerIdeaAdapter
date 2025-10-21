package work.slhaf.adapter.provider;

import com.intellij.codeInsight.daemon.RelatedItemLineMarkerInfo;
import com.intellij.codeInsight.daemon.RelatedItemLineMarkerProvider;
import com.intellij.codeInsight.navigation.NavigationGutterIconBuilder;
import com.intellij.psi.*;
import org.jetbrains.annotations.NotNull;
import work.slhaf.adapter.common.util.AnnotationFinder;

import javax.swing.*;
import java.util.Collection;
import java.util.Objects;

import static work.slhaf.adapter.common.Constant.Capability.*;
import static work.slhaf.adapter.common.Constant.Common.IMPLEMENT_TO_CAPABILITY;
import static work.slhaf.adapter.common.Constant.Common.LACK_CAPABILITY_METHOD;
import static work.slhaf.adapter.common.util.ElementUtil.Method.getMethodSignature;
import static work.slhaf.adapter.common.util.ElementUtil.Method.getMethodToolTipText;

/**
 * 从 CapabilityCore 中方法跳转至 Capability 的抽象方法
 */
public class CapabilityMethodLineMarkerProvider extends PartnerLineMarkerProvider {

    @Override
    protected @NotNull Icon getIcon(PsiMethod targetMethod) {
        return targetMethod == null ? LACK_CAPABILITY_METHOD : IMPLEMENT_TO_CAPABILITY;
    }

    @Override
    protected PsiMethod findTargetMethod(PsiMethod method) {
        String thisSignature = getMethodSignature(method);
        PsiAnnotationMemberValue value = Objects.requireNonNull(Objects.requireNonNull(method.getContainingClass()).getAnnotation(CAPABILITY_CORE_ANNOTATION)).findAttributeValue("value");
        String text = value.getText();
        Collection<PsiClass> classes = AnnotationFinder.findAnnotatedClassesWithValue(method.getProject(), CAPABILITY_ANNOTATION, text);
        for (PsiClass aClass : classes) {
            for (PsiMethod psiMethod : aClass.getMethods()) {
                if (getMethodSignature(psiMethod).equals(thisSignature)) {
                    return psiMethod;
                }
            }
        }
        return null;
    }

    @Override
    protected boolean shouldShowIcon(PsiMethod method) {
        PsiAnnotation[] annotations = method.getAnnotations();
        for (PsiAnnotation annotation : annotations) {
            if (Objects.equals(annotation.getQualifiedName(), CAPABILITY_METHOD_ANNOTATION)) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected boolean insideTargetLocation(PsiMethod method) {
        PsiAnnotation annotation = method.getContainingClass().getAnnotation(CAPABILITY_CORE_ANNOTATION);
        return annotation != null;
    }
}
