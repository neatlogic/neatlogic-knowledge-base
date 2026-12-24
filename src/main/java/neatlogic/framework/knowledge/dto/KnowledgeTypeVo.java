package neatlogic.framework.knowledge.dto;

import com.alibaba.fastjson.JSONObject;
import neatlogic.framework.asynchronization.threadlocal.UserContext;
import neatlogic.framework.common.constvalue.GroupSearch;
import neatlogic.framework.knowledge.constvalue.KnowledgeDocumentVersionStatus;
import neatlogic.framework.knowledge.constvalue.KnowledgeType;

import java.util.Arrays;
import java.util.List;

public class KnowledgeTypeVo {

    private String value;
    private String text;
    private int count;
    // 仅审批菜单提供各状态的数量，默认查询条件中的 statusList 仍为状态值数组。
    private List<JSONObject> statusList;
    private JSONObject defaultCondition;
    public KnowledgeTypeVo(KnowledgeType type) {
        this.value = type.getValue();
        this.text = type.getText();
    }
    public String getValue() {
        return value;
    }
    public void setValue(String value) {
        this.value = value;
    }
    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;
    }
    public int getCount() {
        return count;
    }
    public void setCount(int count) {
        this.count = count;
    }
    public List<JSONObject> getStatusList() {
        return statusList;
    }
    public void setStatusList(List<JSONObject> statusList) {
        this.statusList = statusList;
    }
    public JSONObject getDefaultCondition() {
        if(defaultCondition == null) {
            defaultCondition = new JSONObject();
            defaultCondition.put("type", "documentVersion");
            if(KnowledgeType.WAITINGFORREVIEW.getValue().equals(this.value)) {
                defaultCondition.put("reviewerList", Arrays.asList(GroupSearch.USER.getValuePlugin()+UserContext.get().getUserUuid()));
                defaultCondition.put("statusList", Arrays.asList(KnowledgeDocumentVersionStatus.SUBMITTED.getValue()));
            }else if(KnowledgeType.SHARE.getValue().equals(this.value)){
                defaultCondition.put("lcuList", Arrays.asList(GroupSearch.USER.getValuePlugin()+UserContext.get().getUserUuid()));
                defaultCondition.put("statusList", Arrays.asList(KnowledgeDocumentVersionStatus.ALL.getValue()));
            }else if(KnowledgeType.COLLECT.getValue().equals(this.value)){
                defaultCondition.put("collector", GroupSearch.USER.getValuePlugin()+UserContext.get().getUserUuid());
                defaultCondition.put("type", "document");
                defaultCondition.put("statusList", Arrays.asList(KnowledgeDocumentVersionStatus.PASSED.getValue()));
            }else if(KnowledgeType.DRAFT.getValue().equals(this.value)){
                defaultCondition.put("lcuList",  Arrays.asList(GroupSearch.USER.getValuePlugin()+UserContext.get().getUserUuid()));
                defaultCondition.put("statusList", Arrays.asList(KnowledgeDocumentVersionStatus.DRAFT.getValue()));
            }else if(KnowledgeType.ALL.getValue().equals(this.getValue())) {
                defaultCondition.put("type", "document");
                defaultCondition.put("statusList", Arrays.asList(KnowledgeDocumentVersionStatus.PASSED.getValue()));
            }
            
        }
        return defaultCondition;
    }
}
