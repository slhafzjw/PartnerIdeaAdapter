package work.slhaf.adapter.provider;

import com.intellij.codeInsight.daemon.RelatedItemLineMarkerInfo;
import com.intellij.codeInsight.daemon.RelatedItemLineMarkerProvider;
import com.intellij.codeInsight.navigation.NavigationGutterIconBuilder;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiMethod;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.util.Collection;

import static work.slhaf.adapter.common.util.ElementUtil.Method.getMethodToolTipText;

public abstract class PartnerLineMarkerProvider extends RelatedItemLineMarkerProvider {
    @Override
    protected void collectNavigationMarkers(@NotNull PsiElement element, @NotNull Collection<? super RelatedItemLineMarkerInfo<?>> result) {
        if (!(element instanceof PsiMethod method)) return;
        if (!insideTargetLocation(method)) return;

        if (shouldShowIcon(method)){
            PsiMethod targetMethod = findTargetMethod(method);
            String toolTipText = getMethodToolTipText(targetMethod);
            NavigationGutterIconBuilder<PsiElement> builder =
                    NavigationGutterIconBuilder.create(getIcon(targetMethod))
                            .setTarget(targetMethod == null ? element : targetMethod)
                            .setTooltipText(toolTipText);
            result.add(builder.createLineMarkerInfo(method.getNameIdentifier()));

        }
    }

    protected abstract @NotNull Icon getIcon(PsiMethod targetMethod);

    protected abstract PsiMethod findTargetMethod(PsiMethod method);

    protected abstract boolean shouldShowIcon(PsiMethod method);

    protected abstract boolean insideTargetLocation(PsiMethod method);
}
