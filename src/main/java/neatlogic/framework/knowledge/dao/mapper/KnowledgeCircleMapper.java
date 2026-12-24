package neatlogic.framework.knowledge.dao.mapper;

import com.alibaba.fastjson.JSONObject;
import neatlogic.framework.common.dto.BasePageVo;
import neatlogic.framework.dto.AuthenticationInfoVo;
import neatlogic.framework.knowledge.dto.KnowledgeCircleUserVo;
import neatlogic.framework.knowledge.dto.KnowledgeCircleVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface KnowledgeCircleMapper {

    /** 按指定库匹配角色，未指定库时只判断是否在任一库具有该角色。 */
    int checkCircleRole(@Param("auth") AuthenticationInfoVo auth, @Param("circleId") Long circleId,
                        @Param("roles") List<String> roles);

    /** 详情一次查询当前用户命中的全部本库角色，不展开其他用户的配置。 */
    List<String> getCircleRoles(@Param("auth") AuthenticationInfoVo auth, @Param("circleId") Long circleId);

    /** 串行化同库设置和授权的变更。 */
    Long lockCircle(Long id);

    /** 批量核对授权主体，团队、角色不展开到个人。 */
    List<String> getValidSubjectUuids(@Param("type") String type, @Param("uuids") List<String> uuids);

    /** 仅返回选择器所需的库名和编号。 */
    List<JSONObject> searchCircleOptions(@Param("auth") AuthenticationInfoVo auth, @Param("page") BasePageVo page,
                                         @Param("roles") List<String> roles);

    /** 选择器按相同角色范围统计总数。 */
    int countCircleOptions(@Param("auth") AuthenticationInfoVo auth, @Param("page") BasePageVo page,
                           @Param("roles") List<String> roles);

    /** 分页查询可见知识库的卡片信息，分类树仅需库名和 ID。 */
    List<JSONObject> searchVisibleCircles(@Param("auth") AuthenticationInfoVo auth, @Param("page") BasePageVo page,
                                          @Param("circleId") Long circleId);

    /** 统计当前用户搜索结果的总行数。 */
    int countVisibleCircles(@Param("auth") AuthenticationInfoVo auth, @Param("page") BasePageVo page);

    /** 返回目标库在搜索结果中的序号（从 1 开始），不可见或不匹配时返回空。 */
    Integer getVisibleCirclePosition(@Param("auth") AuthenticationInfoVo auth, @Param("page") BasePageVo page,
                                     @Param("locateId") Long locateId);

    public int checkKnowledgeCircleExistsById(Long id);

    public int checkNameIsRepeat(KnowledgeCircleVo knowledgeCircleVo);

    public int searchKnowledgeCircleCount(KnowledgeCircleVo knowledgeCircleVo);

    public List<KnowledgeCircleVo> searchKnowledgeCircle(KnowledgeCircleVo knowledgeCircleVo);

    /**
     * 按稳定顺序返回当前租户的全部知识库基础信息。
     */
    public List<KnowledgeCircleVo> getAllKnowledgeCircleList();

    public KnowledgeCircleVo getKnowledgeCircleById(Long id);

    public List<KnowledgeCircleUserVo> getKnowledgeCircleUserList(Long knowledgeCircleId);

    public List<KnowledgeCircleUserVo> getKnowledgeCircleUserListByIdAndAuthType(@Param("circleId") Long circleId,@Param("authType") String authType);

    public int checkCircleHasKnowledge(Long id);

    public List<Long> getCircleIdListByUserUuidList(@Param("list") List<String> uuidList);

    public void updateKnowledgeCircle(KnowledgeCircleVo knowledgeCircleVo);

    public void insertKnowledgeCircle(KnowledgeCircleVo knowledgeCircleVo);

    public void batchInsertKnowledgeCircleUser(@Param("list") List<KnowledgeCircleUserVo> list);

    public void deleteKnowledgeCircleById(Long id);

    public void deleteKnowledgeCircleUserById(Long circleId);
}
