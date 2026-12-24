package neatlogic.framework.knowledge.dto;

import neatlogic.framework.common.constvalue.ApiParamType;
import neatlogic.framework.restful.annotation.EntityField;
import neatlogic.framework.util.$;

import java.util.List;

public class KnowledgeCircleUserVo {
	/** 各能力分别匹配全部授权来源，同一用户命中多个角色时取并集。 */
	public static final List<String> ADMIN_ROLES = List.of(AuthType.ADMIN.getValue());
	public static final List<String> REVIEW_ROLES = List.of(AuthType.ADMIN.getValue(), AuthType.APPROVER.getValue());
	public static final List<String> EDIT_ROLES = List.of(AuthType.ADMIN.getValue(), AuthType.APPROVER.getValue(), AuthType.MEMBER.getValue());
	public static final List<String> READ_ROLES = List.of(AuthType.ADMIN.getValue(), AuthType.APPROVER.getValue(), AuthType.MEMBER.getValue(), AuthType.READER.getValue());

	public enum AuthType {
		APPROVER("approver", "审批人"), MEMBER("member", "可编辑成员"),
		READER("reader", "可阅读成员"), ADMIN("admin", "管理员");

		private String name;
		private String text;

		private AuthType(String _name, String _text) {
			this.name = _name;
			this.text = _text;
		}

		public String getValue() {
			return name;
		}

		public String getText() {
			return $.t(text);
		}

		public static String getText(String name) {
			for (AuthType s : AuthType.values()) {
				if (s.getValue().equals(name)) {
					return s.getText();
				}
			}
			return "";
		}
	}

	@EntityField(name = "term.knowledge.circleid", type = ApiParamType.LONG)
	private Long knowledgeCircleId;
	@EntityField(name = "用户/角色/分组UUID", type = ApiParamType.STRING)
	private String uuid;
	@EntityField(name = "类型", type = ApiParamType.STRING)
	private String type;
	@EntityField(name = "知识库角色（管理员、审批人、可编辑成员、可阅读成员）", type = ApiParamType.STRING)
	private String authType;

	public KnowledgeCircleUserVo() {}

	public Long getKnowledgeCircleId() {
		return knowledgeCircleId;
	}

	public void setKnowledgeCircleId(Long knowledgeCircleId) {
		this.knowledgeCircleId = knowledgeCircleId;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getAuthType() {
		return authType;
	}

	public void setAuthType(String authType) {
		this.authType = authType;
	}
}
