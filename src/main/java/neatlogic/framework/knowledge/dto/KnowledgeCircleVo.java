package neatlogic.framework.knowledge.dto;

import com.alibaba.fastjson.annotation.JSONField;
import neatlogic.framework.common.constvalue.ApiParamType;
import neatlogic.framework.common.constvalue.GroupSearch;
import neatlogic.framework.common.dto.BasePageVo;
import neatlogic.framework.dto.UserVo;
import neatlogic.framework.restful.annotation.EntityField;
import neatlogic.framework.util.SnowflakeUtil;

import java.util.ArrayList;
import java.util.List;

public class KnowledgeCircleVo extends BasePageVo {

	@EntityField(name = "term.knowledge.circleid", type = ApiParamType.LONG)
	private Long id;
	@EntityField(name = "term.knowledge.circlename", type = ApiParamType.STRING)
	private String name;
	@EntityField(name = "知识库简介", type = ApiParamType.STRING)
	private String description;
	@EntityField(name = "知识库图标", type = ApiParamType.STRING)
	private String icon;
	@EntityField(name = "知识库封面", type = ApiParamType.STRING)
	private String cover;
	@EntityField(name = "知识文档数", type = ApiParamType.INTEGER)
	private Integer documentCount;
	@EntityField(name = "成员数", type = ApiParamType.INTEGER)
	private Integer memberCount;
	@EntityField(name = "审批人用户名列表", type = ApiParamType.JSONARRAY)
	private List<String> approverNameList;
	@EntityField(name = "审批人用户列表", type = ApiParamType.JSONARRAY)
	private List<UserVo> approverVoList;
	@EntityField(name = "审批人列表", type = ApiParamType.JSONARRAY)
	private List<String> approverList;
	@EntityField(name = "管理员列表", type = ApiParamType.JSONARRAY)
	private List<String> adminList;
	@EntityField(name = "可阅读成员列表", type = ApiParamType.JSONARRAY)
	private List<String> readerList;
	@EntityField(name = "成员授权版本", type = ApiParamType.STRING)
	private String memberVersion;
	@EntityField(name = "可管理本库", type = ApiParamType.INTEGER)
	private Integer canManage;
	@EntityField(name = "可编辑文档", type = ApiParamType.INTEGER)
	private Integer canEdit;
	@EntityField(name = "可审批文档", type = ApiParamType.INTEGER)
	private Integer canReview;
	@EntityField(name = "有删库权限", type = ApiParamType.INTEGER)
	private Integer canDeleteCircle;
	@EntityField(name = "可编辑成员列表", type = ApiParamType.JSONARRAY)
	private List<String> memberList;
	@EntityField(name = "知识文档类型列表", type = ApiParamType.JSONARRAY)
	private List<KnowledgeDocumentTypeVo> documentTypeList;

	/** 知识库关联的所有对象，包括用户、组、角色 */
	@JSONField(serialize = false)
	private List<KnowledgeCircleUserVo> authList;

	public KnowledgeCircleVo() {}

	public Long getId() {
		if(id == null){
			id = SnowflakeUtil.uniqueLong();
		}
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getIcon() {
		return icon;
	}

	public void setIcon(String icon) {
		this.icon = icon;
	}

	public String getCover() {
		return cover;
	}

	public void setCover(String cover) {
		this.cover = cover;
	}

	public Integer getDocumentCount() {
		return documentCount;
	}

	public void setDocumentCount(Integer documentCount) {
		this.documentCount = documentCount;
	}

	public Integer getMemberCount() {
		return memberCount;
	}

	public void setMemberCount(Integer memberCount) {
		this.memberCount = memberCount;
	}

	public List<String> getApproverNameList() {
		return approverNameList;
	}

	public void setApproverNameList(List<String> approverNameList) {
		this.approverNameList = approverNameList;
	}

	/** 未加载授权时不返回名单，加载后空分组返回空数组。 */
	private List<String> subjects(KnowledgeCircleUserVo.AuthType role) {
		if (authList == null) {
			return null;
		}
		List<String> subjects = new ArrayList<>();
		for (KnowledgeCircleUserVo vo : authList) {
			GroupSearch group = GroupSearch.getGroupSearch(vo.getType());
			if (group != null && role.getValue().equals(vo.getAuthType())) {
				subjects.add(group.getValuePlugin() + vo.getUuid());
			}
		}
		return subjects;
	}

	public List<String> getApproverList() {
		if (approverList == null) {
			return subjects(KnowledgeCircleUserVo.AuthType.APPROVER);
		}
		return approverList;
	}

	public void setApproverList(List<String> approverList) {
		this.approverList = approverList;
	}

	public List<String> getMemberList() {
		if (memberList == null) {
			return subjects(KnowledgeCircleUserVo.AuthType.MEMBER);
		}
		return memberList;
	}

	public void setMemberList(List<String> memberList) {
		this.memberList = memberList;
	}

	public List<String> getAdminList() {
		if (adminList == null) {
			return subjects(KnowledgeCircleUserVo.AuthType.ADMIN);
		}
		return adminList;
	}

	public void setAdminList(List<String> adminList) {
		this.adminList = adminList;
	}

	public List<String> getReaderList() {
		if (readerList == null) {
			return subjects(KnowledgeCircleUserVo.AuthType.READER);
		}
		return readerList;
	}

	public void setReaderList(List<String> readerList) {
		this.readerList = readerList;
	}

	public String getMemberVersion() {
		return memberVersion;
	}

	public void setMemberVersion(String memberVersion) {
		this.memberVersion = memberVersion;
	}

	public Integer getCanManage() {
		return canManage;
	}

	public void setCanManage(Integer canManage) {
		this.canManage = canManage;
	}

	public Integer getCanEdit() {
		return canEdit;
	}

	public void setCanEdit(Integer canEdit) {
		this.canEdit = canEdit;
	}

	public Integer getCanReview() {
		return canReview;
	}

	public void setCanReview(Integer canReview) {
		this.canReview = canReview;
	}

	public Integer getCanDeleteCircle() {
		return canDeleteCircle;
	}

	public void setCanDeleteCircle(Integer canDeleteCircle) {
		this.canDeleteCircle = canDeleteCircle;
	}

	public List<KnowledgeCircleUserVo> getAuthList() {
		return authList;
	}

	public void setAuthList(List<KnowledgeCircleUserVo> authList) {
		this.authList = authList;
	}

	public List<KnowledgeDocumentTypeVo> getDocumentTypeList() {
		return documentTypeList;
	}

	public void setDocumentTypeList(List<KnowledgeDocumentTypeVo> documentTypeList) {
		this.documentTypeList = documentTypeList;
	}

	public List<UserVo> getApproverVoList() {
		return approverVoList;
	}

	public void setApproverVoList(List<UserVo> approverVoList) {
		this.approverVoList = approverVoList;
	}
}
